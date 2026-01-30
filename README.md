# 📦 Inventory Control System (Java + MySQL)

Este é um sistema de controle de inventário desenvolvido em Java, utilizando o banco de dados MySQL para persistência. O projeto foca na implementação de um CRUD completo com padrões de projeto e boas práticas de segurança.

## 🚀 Funcionalidades

- **Cadastrar Produtos:** Nome, preço e quantidade.
- **Listar Produtos:** Exibição formatada dos dados do banco.
- **Atualizar Produtos:** Edição de informações via ID.
- **Excluir Produtos:** Remoção de itens do estoque.
- **Persistência em Banco de Dados:** Integração total com MySQL.

## 🛠️ Tecnologias Utilizadas

- **Linguagem:** Java (JDK 17+)
- **Banco de Dados:** MySQL
- **Conector:** JDBC (Java Database Connectivity)
- **Arquitetura:** Padrão DAO (Data Access Object)

## 🔒 Segurança e Configuração

Uma das prioridades deste projeto foi a segurança das credenciais. O sistema utiliza um arquivo `db.properties` para gerenciar a conexão com o banco de dados, o qual está devidamente ignorado pelo `.gitignore`.

### Como configurar o ambiente:

1. Clone o repositório:
   ```bash
   git clone https://github.com/SEU_USUARIO/NOME_DO_REPO.git