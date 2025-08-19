# 🖥️ ForumHub

O **ForumHub** é um projeto criado para o **challenge do programa Alura ONE** de API REST desenvolvido com **Spring Boot**, **Spring Security**, **JWT** e **MySQL**, para gerenciar fóruns de estudo.  
Ele inclui autenticação, gerenciamento de usuários e tópicos, além de dados iniciais para testes.

---

## 🎯 Objetivos

- Criar uma API REST seguindo boas práticas.
- Implementar autenticação JWT para segurança.
- Persistir dados com **MySQL** usando **Spring Data JPA**.
- Facilitar testes com **Insomnia** usando dados iniciais (admin + tópicos).

---

## ⚙️ Tecnologias utilizadas

- Java 17
- Spring Boot
- Spring Security + JWT
- Spring Data JPA
- MySQL 8+
- Lombok
- Flyway

---

🚀 Executando o projeto

**1 - Clone o repositório:**

```
git clone https://github.com/seu-usuario/forumhub.git
```

**2 - Abra no IDE de sua preferência (IntelliJ, VSCode, Eclipse).**

**3 - Execute a aplicação: ForumHubApplication.java.**

**4 - O projeto cria usuário admin e tópicos iniciais automaticamente.**

# 🔐 Segurança

- Autenticação baseada em JWT.

- Senhas armazenadas com BCrypt.

- Endpoints /login e /users para criação de usuários são permitidos, outros exigem token.
 
# 📝 Estrutura do projeto

```
src/main/java/com/forumhub
├── controller
│   ├── AuthController.java
│   ├── UsuarioController.java
│   └── TopicoController.java
├── domain
│   ├── topic
│   │   ├── Topico.java
│   │   └── TopicoRepository.java
│   └── user
│       ├── Usuario.java
│       └── UsuarioRepository.java
├── infra
│   ├── DataInitializer.java
│   ├── security
│   │   ├── CustomUserDetailsService.java
│   │   ├── SecurityConfigurations.java
│   │   ├── SecurityFilter.java
│   │   └── TokenService.java
│   └── springdoc (opcional, pode remover)
└── service
    ├── TopicoService.java
    └── UsuarioService.java
```

## Créditos

Desenvolvido por [Ana Jessica](https://github.com/anajessicaa)