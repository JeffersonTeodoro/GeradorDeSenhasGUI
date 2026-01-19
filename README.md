# 🔐 Gerador de Senhas com JavaFX

Este projeto é um **Gerador de Senhas** desenvolvido em **Java** utilizando **JavaFX** para a interface gráfica.
Ele permite que o usuário defina o tamanho da senha e gere automaticamente uma senha segura contendo letras, números e caracteres especiais.

---

## 📸 Preview do Projeto

Interface simples e intuitiva, com tema escuro e visual moderno.

---

## 🚀 Funcionalidades

* Definição do tamanho da senha pelo usuário
* Geração de senhas aleatórias seguras
* Uso de `SecureRandom` para maior segurança
* Interface gráfica criada com JavaFX
* Campo de senha somente leitura

---

## 🛠️ Tecnologias Utilizadas

* **Java**
* **JavaFX**
* **SecureRandom** (java.security)

---

## 📂 Estrutura do Projeto

```
GeradorDeSenhasGUI.java
```

Projeto simples, ideal para estudos e portfólio.

---

## ▶️ Como Executar o Projeto

### Pré-requisitos

* Java JDK 17 ou superior
* JavaFX configurado no seu ambiente

### Passos

1. Clone este repositório:

```bash
git clone https://github.com/seu-usuario/seu-repositorio.git
```

2. Abra o projeto em uma IDE (IntelliJ IDEA, Eclipse ou VS Code)

3. Execute a classe:

```java
GeradorDeSenhasGUI.java
```

---

## 🔑 Como Funciona a Geração da Senha

O método abaixo utiliza `SecureRandom` para garantir maior aleatoriedade e segurança:

```java
public static String gerarSenha(int comprimento) {
    String caracteres = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789!@#$%^&*()-_=+[]{}|;:,.<>?/";
    SecureRandom random = new SecureRandom();
    StringBuilder senha = new StringBuilder();

    for (int i = 0; i < comprimento; i++) {
        int index = random.nextInt(caracteres.length());
        senha.append(caracteres.charAt(index));
    }
    return senha.toString();
}
```

---

## 🎯 Objetivo do Projeto

Este projeto foi criado com fins educacionais, para praticar:

* JavaFX
* Eventos de interface gráfica
* Manipulação de strings
* Boas práticas iniciais em Java

---

## 📌 Melhorias Futuras

* Validação de entrada (impedir letras no tamanho)
* Opção para escolher tipos de caracteres
* Botão para copiar senha
* Layout aprimorado com CSS externo

---

## 👨‍💻 Autor

Desenvolvido por **Jefferson Teodoro**
📌 Estudante de Java e desenvolvimento de software

---

⭐ Se gostou do projeto, deixe uma estrela no repositório!