# Starten mit einem minimalen JDK-Image auf Ubuntu-Basis.
# Dieses Image ist deutlich kleiner als das devcontainers-Basis-Image.
FROM eclipse-temurin:17-jdk-jammy

# Argumente für den non-root Benutzer, den wir erstellen werden.
ARG USERNAME=vscode
ARG USER_UID=1000
ARG USER_GID=$USER_UID

# Installiere die absolut notwendigen Werkzeuge und räume danach auf.
# Alles in einem RUN-Befehl, um die Layer-Größe zu minimieren.
RUN apt-get update && export DEBIAN_FRONTEND=noninteractive \
    && apt-get -y install --no-install-recommends \
    gnupg \
    curl \
    git \
    sudo \
    && apt-get autoremove -y && apt-get clean -y && rm -rf /var/lib/apt/lists/*

# Installation von sbt (Scala Build Tool)
RUN echo "deb https://repo.scala-sbt.org/scalasbt/debian all main" | tee /etc/apt/sources.list.d/sbt.list \
    && echo "deb https://repo.scala-sbt.org/scalasbt/debian /" | tee /etc/apt/sources.list.d/sbt_old.list \
    && curl -sL "https://keyserver.ubuntu.com/pks/lookup?op=get&search=0x2EE0EA64E40A89B84B2DF73499E82A75642AC823" | gpg --no-default-keyring --keyring gnupg-ring:/etc/apt/trusted.gpg.d/scalasbt-release.gpg --import \
    && chmod 644 /etc/apt/trusted.gpg.d/scalasbt-release.gpg \
    && apt-get update && apt-get -y install --no-install-recommends sbt \
    && apt-get clean -y && rm -rf /var/lib/apt/lists/*

# Erstelle den non-root Benutzer, den VS Code erwartet.
RUN groupadd --gid $USER_GID $USERNAME \
    && useradd --uid $USER_UID --gid $USER_GID -m $USERNAME \
    && echo $USERNAME ALL=\(root\) NOPASSWD:ALL > /etc/sudoers.d/$USERNAME \
    && chmod 0440 /etc/sudoers.d/$USERNAME

# Konfiguriere sbt, um den Cache im Workspace zu speichern.
ENV SBT_OPTS="-Dsbt.ivy.home=/workspace/.ivy2 -Dsbt.boot.directory=/workspace/.sbt/boot"

# Wechsle zum non-root Benutzer.
USER $USERNAME
WORKDIR /workspace

# Führe einen initialen sbt-Lauf aus, um Abhängigkeiten herunterzuladen.
RUN sbt --version