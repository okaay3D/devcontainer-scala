# Start with a minimal JDK image based on Ubuntu.
# This image is significantly smaller than the devcontainers base image.
FROM eclipse-temurin:17-jdk-jammy

# Arguments for the non-root user we will create.
ARG USERNAME=vscode
ARG USER_UID=1000
ARG USER_GID=$USER_UID

# Install the absolutely necessary tools and clean up afterwards.
# Everything in one RUN command to minimize layer size.
RUN apt-get update && export DEBIAN_FRONTEND=noninteractive \
    && apt-get -y install --no-install-recommends \
    openjdk-17-source \
    gnupg \
    curl \
    git \
    sudo \
    && apt-get autoremove -y && apt-get clean -y && rm -rf /var/lib/apt/lists/*


# Create an architecture-independent symlink so that Metals can find the JDK sources
RUN ln -s /usr/lib/jvm/openjdk-17/lib/src.zip /opt/java/openjdk/lib/src.zip

# Installation of sbt (Scala Build Tool)
RUN echo "deb https://repo.scala-sbt.org/scalasbt/debian all main" | tee /etc/apt/sources.list.d/sbt.list \
    && echo "deb https://repo.scala-sbt.org/scalasbt/debian /" | tee /etc/apt/sources.list.d/sbt_old.list \
    && curl -sL "https://keyserver.ubuntu.com/pks/lookup?op=get&search=0x2EE0EA64E40A89B84B2DF73499E82A75642AC823" | gpg --no-default-keyring --keyring gnupg-ring:/etc/apt/trusted.gpg.d/scalasbt-release.gpg --import \
    && chmod 644 /etc/apt/trusted.gpg.d/scalasbt-release.gpg \
    && apt-get update && apt-get -y install --no-install-recommends sbt \
    && apt-get clean -y && rm -rf /var/lib/apt/lists/*

# Create the non-root user that VS Code expects.
RUN groupadd --gid $USER_GID $USERNAME \
    && useradd --uid $USER_UID --gid $USER_GID -m $USERNAME \
    && echo $USERNAME ALL=\(root\) NOPASSWD:ALL > /etc/sudoers.d/$USERNAME \
    && chmod 0440 /etc/sudoers.d/$USERNAME

# Configure sbt to store the cache in the workspace.
ENV SBT_OPTS="-Dsbt.ivy.home=/workspace/.ivy2 -Dsbt.boot.directory=/workspace/.sbt/boot"

# Switch to the non-root user.
USER $USERNAME
WORKDIR /workspace

# Run an initial sbt run to download dependencies.
RUN sbt --version