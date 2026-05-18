🔐 Decodificando Mensagem Secreta — Desafio de Vaga de Emprego
Solução em Java para um desafio técnico de processo seletivo que decodifica uma mensagem secreta escondida em um documento público do Google Docs utilizando técnicas de Web Scraping.
📖 Sobre o Desafio
O desafio consiste em receber uma URL de um Google Docs publicado, fazer o scraping do seu conteúdo HTML, parsear uma tabela de dados contendo caracteres Unicode e suas posições em um grid 2D, e imprimir os caracteres nas posições corretas para revelar uma mensagem secreta formada por letras maiúsculas.
🔍 Como Funciona

Web Scraping — A aplicação busca a página do Google Docs exportada como HTML utilizando URL e BufferedReader nativos do Java, abrindo um stream HTTP diretamente com o documento
Parsing do HTML — O HTML bruto é parseado com a biblioteca Jsoup, que seleciona apenas o elemento <table> e extrai as células de cada linha, ignorando todo o restante do conteúdo da página
Construção do Grid — Os dados extraídos (x-coordenada, caractere, y-coordenada) são usados para calcular dinamicamente as dimensões do grid e preencher um array 2D String[][], com posições vazias preenchidas com espaço
Renderização da Mensagem — O grid é impresso de baixo para cima para que y=0 sempre corresponda ao canto superior esquerdo, renderizando corretamente a mensagem secreta em fonte de largura fixa

🛠️ Tecnologias e Bibliotecas

Java 25
Jsoup 1.17.2 — Parsing de HTML e Web Scraping
Maven — Gerenciamento de dependências

📐 Princípios de Design
O código foi escrito seguindo os princípios de Clean Code:

Princípio da Responsabilidade Única — cada método faz exatamente uma coisa
Constantes nomeadas no lugar de números mágicos
Nomes descritivos de variáveis e métodos
Comentários em inglês em todos os métodos

🚀 Como Executar
bash# Clone o repositório
git clone https://github.com/Guest4hu/SecretMessage-DataAnalist.git

# Execute pelo IntelliJ ou Maven
mvn compile exec:java
Quando solicitado, cole a URL do Google Docs publicado (deve começar com https://docs.google.com e terminar com /pub).