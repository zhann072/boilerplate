FROM maven:3.9.9-eclipse-temurin-17

RUN apt-get update \
    && apt-get install -y --no-install-recommends git curl tmux ca-certificates openssh-server \
    && mkdir -p /run/sshd \
    && echo 'root:root' | chpasswd \
    && sed -i 's/#PermitRootLogin prohibit-password/PermitRootLogin yes/' /etc/ssh/sshd_config \
    && sed -i 's/#PasswordAuthentication yes/PasswordAuthentication yes/' /etc/ssh/sshd_config \
    && sed -i 's@UsePAM yes@UsePAM no@' /etc/ssh/sshd_config \
    && ssh-keygen -A \
    && rm -rf /var/lib/apt/lists/*

WORKDIR /app

COPY . /app

RUN chmod +x mvnw \
    && mkdir -p /app/var/logs \
    && if [ ! -d .git ]; then \
        git init; \
        git config user.name "workspace"; \
        git config user.email "workspace@example.com"; \
        git add -A; \
        git commit -m "Initial workspace snapshot"; \
    fi

RUN ./mvnw -q -DskipTests dependency:go-offline || mvn -q -DskipTests dependency:go-offline || true

EXPOSE 22

CMD ["/usr/sbin/sshd", "-D", "-e"]
