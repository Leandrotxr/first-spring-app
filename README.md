# 🌀 First Spring App

Aplicação simples desenvolvida em **Spring Boot**, criada para demonstrar a estrutura básica de um projeto RESTful, incluindo o uso de *controllers*, *services*, *domain models* e *configuration classes*.

---

## 🚀 Tecnologias utilizadas

- **Java 17+**
- **Spring Boot**
  - Spring Web
  - Spring Context
- **Maven** para gerenciamento de dependências
- **IntelliJ IDEA** (IDE recomendada)

---

## 📂 Estrutura do Projeto

```
first-spring-app/
├── src/
│   ├── main/
│   │   ├── java/com/leandro/first_spring_app/
│   │   │   ├── configuration/
│   │   │   │   └── HelloConfiguration.java
│   │   │   ├── controller/
│   │   │   │   └── HelloWorldController.java
│   │   │   ├── domain/
│   │   │   │   └── User.java
│   │   │   ├── service/
│   │   │   │   └── HelloWorldService.java
│   │   │   └── FirstSpringAppApplication.java
│   │   └── resources/
│   │       ├── static/
│   │       ├── templates/
│   │       └── application.properties
│   └── test/
│       └── ...
├── pom.xml
└── README.md
```

---

## 🧩 Descrição das principais classes

### `HelloWorldController`
Classe responsável por expor os endpoints REST da aplicação.

**Endpoints principais:**
- `GET /hello-world` → Retorna uma mensagem de saudação.
- `POST /hello-world/{id}` → Recebe um `id` e retorna uma saudação personalizada.

### `HelloWorldService`
Contém a lógica de negócio da aplicação.  
É injetada no controller usando `@Autowired`.

### `User`
Classe de domínio que representa um usuário.

### `HelloConfiguration`
Classe de configuração do Spring, responsável por criar *beans* e ajustar dependências quando necessário.

---

## ⚙️ Como executar o projeto

### Pré-requisitos
- Java JDK 17+
- Maven instalado e configurado no PATH

### Passos
1. Clone este repositório:
   ```bash
   git clone https://github.com/seu-usuario/first-spring-app.git
   cd first-spring-app
   ```

2. Compile o projeto:
   ```bash
   mvn clean install
   ```

3. Execute a aplicação:
   ```bash
   mvn spring-boot:run
   ```

4. Acesse no navegador:
   ```
   http://localhost:8080/hello-world
   ```

---

## 🧠 Conceitos utilizados

- **Injeção de dependência** com `@Autowired`
- **Criação de endpoints REST** usando `@RestController`, `@GetMapping`, `@PostMapping`
- **Organização em camadas** (`controller`, `service`, `domain`, `configuration`)
- **Stateless vs Stateful** — explicação no controller (comentários no código)

---

## 🧰 Exemplo de requisição

### GET `/hello-world`
**Resposta:**
```json
"Hello Leandro"
```

### POST `/hello-world/{id}`
**Exemplo:**
```bash
curl -X POST http://localhost:8080/hello-world/123
```

**Resposta:**
```json
"Hello Leandro123"
```

---

## 👨‍💻 Autor

**Leandro Teixeira**  
📧 leandro.teixeira@gec.inatel.br  
