# 🌐 Tradutor de Artigos Técnicos com Azure AI

Este projeto é a solução para o desafio de projeto prático da DIO, focado em consumir as APIs de Inteligência Artificial da Microsoft (Azure Translator) para realizar a tradução automatizada de documentos técnicos.

## 🚀 Tecnologias Utilizadas
* **Java 21:** Utilizando o `java.net.http.HttpClient` nativo para requisições mais limpas e performáticas.
* **Azure AI Services (Translator):** API de processamento de linguagem natural da Microsoft.

## ⚙️ Como executar o projeto

### Pré-requisitos
1. Ter o **Java JDK 21** instalado na máquina.
2. Criar uma conta no [Portal do Azure](https://portal.azure.com/).
3. Criar um recurso do tipo **Translator** e obter sua `Key` e `Region`.

### Passo a Passo
1. Clone este repositório.
2. Abra o arquivo `TradutorArtigos.java`.
3. Substitua as variáveis `AZURE_KEY` e `AZURE_REGION` pelas credenciais que você gerou no Azure.
4. (Opcional) Edite o arquivo `artigo-tecnico.txt` com o texto em inglês que deseja traduzir.
5. Compile e execute o código:
   ```bash
   javac TradutorArtigos.java
   java TradutorArtigos