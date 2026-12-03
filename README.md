# Automação de Testes E2E - Lojas Renner

Projeto de automação de testes funcionais End-to-End (E2E) desenvolvido como estudo de caso para o **Projeto Científico FADERGS**.

A suíte utiliza **Java 21, Selenium WebDriver, JUnit 5, Maven e Page Object Model (POM)** para validar funcionalidades do e-commerce Lojas Renner por meio da interface real da aplicação.

## Resultado final

```text
20 testes executados
20 testes aprovados
0 falhas
Taxa de aprovação: 100%

Tempo inicial: 8 min 33 s
Melhor tempo otimizado: 1 min 53 s
Redução aproximada: 78%
```

A otimização reduziu significativamente o tempo de execução, mantendo os 20 casos de teste independentes e aprovados.

---

## Objetivo

Desenvolver uma suíte automatizada para validar fluxos relevantes de um e-commerce real, aplicando conceitos de Qualidade de Software, testes funcionais de caixa-preta e automação E2E.

Funcionalidades cobertas:

- Login
- Cadastro
- Busca de produtos
- Filtros de pesquisa
- Carrinho de compras
- Recuperação de senha

---

## Tecnologias utilizadas

| Tecnologia | Versão | Finalidade |
|---|---:|---|
| Java | 21 | Linguagem principal |
| Selenium WebDriver | 4.34.0 | Automação do navegador |
| JUnit 5 | 5.13.4 | Execução e validação dos testes |
| Maven | - | Gerenciamento de dependências |
| Maven Surefire Plugin | 3.5.3 | Execução da suíte |
| dotenv-java | 3.0.0 | Variáveis de ambiente |
| Google Chrome | 158 durante as execuções registradas | Navegador utilizado |
| IntelliJ IDEA | - | Desenvolvimento e execução |
| Git / GitHub | - | Versionamento |
| Page Object Model | - | Organização da automação |

---

## Arquitetura

O projeto utiliza o padrão **Page Object Model (POM)**, separando os casos de teste dos seletores e das ações realizadas na interface.

```text
src/test/
├── java/
│   ├── base/
│   │   ├── BaseTest.java
│   │   └── BasePage.java
│   ├── pages/
│   │   ├── LoginPage.java
│   │   ├── CadastroPage.java
│   │   ├── BuscaPage.java
│   │   ├── FiltroPage.java
│   │   ├── CarrinhoPage.java
│   │   └── RecuperacaoSenhaPage.java
│   ├── tests/
│   │   ├── LoginTests.java
│   │   ├── CadastroTests.java
│   │   ├── BuscaTests.java
│   │   ├── FiltroTests.java
│   │   ├── CarrinhoTests.java
│   │   └── RecuperacaoSenhaTests.java
│   └── utils/
│       ├── ConfigReader.java
│       └── DriverFactory.java
└── resources/
    └── junit-platform.properties
```

### Principais responsabilidades

- **BaseTest:** controla a inicialização do navegador, a preparação de cada teste, a limpeza de estado e o encerramento da sessão.
- **BasePage:** centraliza operações comuns como espera, clique, digitação e rolagem.
- **Pages:** armazenam os seletores e as ações de cada funcionalidade.
- **Tests:** definem os cenários, entradas e validações.
- **DriverFactory:** cria e configura o ChromeDriver.
- **ConfigReader:** lê as variáveis do arquivo `.env`.
- **junit-platform.properties:** configura a execução paralela das classes de teste.

### Variáveis de ambiente

O cenário de login válido utiliza:

```env
APP_USER=usuario
APP_PASS=senha
```

As credenciais são externalizadas para facilitar a configuração e evitar o armazenamento de senhas no código-fonte.

O arquivo `.env` não deve ser versionado.

---

## Estratégia de testes

Foram aplicadas técnicas de teste funcional de caixa-preta, incluindo:

- Partição de Equivalência;
- Análise de Valor Limite;
- cenários positivos e negativos;
- combinação de condições;
- transição de estados.

Os testes foram desenvolvidos considerando o comportamento real da aplicação e suas restrições de segurança.

Por utilizar um ambiente público de produção, foram evitadas operações como pagamento real, bypass de CAPTCHA, OTP, acesso a e-mail e alteração efetiva de senha.

---

## Classificação dos Testes

A suíte é composta principalmente por **testes funcionais End-to-End (E2E) de caixa-preta**.

| Tipo de teste | Aplicação no projeto |
|---|---|
| **Funcional** | Verifica o comportamento de funcionalidades como login, cadastro, busca, filtros e carrinho. |
| **End-to-End (E2E)** | Simula fluxos realizados pelo usuário, interagindo com a interface real da aplicação. |
| **Caixa-preta** | Analisa entradas e resultados sem depender do conhecimento do código interno da Renner. |
| **Positivo** | Verifica comportamentos esperados com entradas aceitas, como buscar `camiseta`. |
| **Negativo** | Verifica o tratamento de entradas inválidas, como CPF incorreto, senha fraca e cupom inválido. |
| **Regressão** | Permite executar novamente os cenários após alterações para verificar se comportamentos anteriormente aprovados continuam funcionando. |

### Testes de regressão

Os 20 casos também podem ser utilizados como uma **suíte de regressão**.

Durante o desenvolvimento, após alterações em seletores, sincronização e configuração da automação, os testes foram executados novamente para verificar se continuavam funcionando.

Esse processo foi importante principalmente durante as otimizações de desempenho, quando o tempo total foi reduzido sem remover funcionalidades dos cenários.

### Testes unitários e de integração

Embora não sejam o foco desta implementação, esses níveis de teste também são importantes na Qualidade de Software.

| Tipo | O que verifica |
|---|---|
| **Unitário** | Uma pequena unidade do código, como um método ou classe, de maneira isolada. |
| **Integração** | A comunicação entre componentes, módulos, serviços ou APIs. |
| **End-to-End** | O funcionamento de um fluxo completo pela perspectiva do usuário. |

Neste projeto, não foram implementadas suítes unitárias ou de integração separadas. O foco foi a validação funcional pela interface web.

---

## Cobertura

| Módulo | Casos | Resultado |
|---|---|---:|
| Login | CT001 a CT004 | 4/4 ✅ |
| Cadastro | CT005 a CT008 | 4/4 ✅ |
| Busca | CT009 a CT011 | 3/3 ✅ |
| Filtros | CT012 a CT014 | 3/3 ✅ |
| Carrinho | CT015 a CT018 | 4/4 ✅ |
| Recuperação de senha | CT019 e CT020 | 2/2 ✅ |
| **Total** | **CT001 a CT020** | **20/20 ✅** |

---

# Casos de Teste

## Login

### CT001 - E-mail ou Login inválido

**Passos**

1. Acessar o site das Lojas Renner.
2. Abrir a tela de login.
3. Informar um login inválido.
4. Informar uma senha qualquer.
5. Clicar em ENTRAR.
6. Observar o retorno apresentado pela aplicação.

**Pré-condições**
- Site acessível.
- Usuário não autenticado.
- Tela de login disponível.

**Entrada**

```text
Login: emailinvalido
Senha: Senha123
```

**Resultado esperado**

O sistema deve rejeitar a tentativa de autenticação.

**Resultado obtido**

A tentativa foi rejeitada e a aplicação apresentou orientação para tentar novamente.

**Status:** ✅ Aprovado

---

### CT002 - Senha vazia

**Passos**

1. Acessar o site das Lojas Renner.
2. Abrir a tela de login.
3. Informar um e-mail.
4. Deixar o campo senha em branco.
5. Clicar em ENTRAR.
6. Verificar a validação apresentada.

**Pré-condições**
- Tela de login disponível.
- E-mail preenchido.

**Entrada**

```text
E-mail: teste@email.com
Senha: vazio
```

**Resultado esperado**

O sistema deve informar que a senha é obrigatória.

**Resultado obtido**

A aplicação apresentou a validação de campo obrigatório.

**Status:** ✅ Aprovado

---

### CT003 - Credenciais inválidas ou fictícias

**Passos**

1. Acessar o site das Lojas Renner.
2. Abrir a tela de login.
3. Informar um e-mail fictício.
4. Informar uma senha fictícia.
5. Clicar em ENTRAR.
6. Verificar a mensagem retornada pelo sistema.

**Pré-condições**
- Usuário não autenticado.
- Tela de login disponível.

**Entrada**

```text
E-mail: usuario.ficticio@teste.com
Senha: SenhaFicticia123
```

**Resultado esperado**

O sistema não deve autenticar as credenciais informadas.

**Resultado obtido**

A aplicação informou que as credenciais eram inválidas.

**Status:** ✅ Aprovado

---

### CT004 - Login válido

**Passos**

1. Acessar o site das Lojas Renner.
2. Abrir a tela de login.
3. Informar usuário válido carregado do arquivo `.env`.
4. Informar senha válida carregada do arquivo `.env`.
5. Clicar em ENTRAR.
6. Validar o processamento da autenticação.

**Pré-condições**
- Conta disponível para execução.
- `APP_USER` e `APP_PASS` configurados no `.env`.

**Ação**

Realizar login utilizando as credenciais configuradas.

**Resultado esperado**

O login deve ser processado corretamente.

**Resultado obtido**

O fluxo foi processado e a aplicação permaneceu no domínio esperado das Lojas Renner.

**Status:** ✅ Aprovado

### Evidência

![Testes de Login](docs/evidencias/login-testes.png?v=2)

---

## Cadastro

### CT005 - Campos obrigatórios vazios

**Passos**

1. Acessar o site.
2. Abrir a tela de cadastro.
3. Não preencher os campos obrigatórios.
4. Clicar em CADASTRAR.
5. Verificar as validações exibidas.

**Pré-condições**
- Formulário de cadastro disponível.

**Ação**

Tentar concluir o cadastro sem preencher os campos obrigatórios.

**Resultado esperado**

O sistema deve indicar os campos obrigatórios não preenchidos.

**Resultado obtido**

Foi apresentada a mensagem:

```text
este campo é obrigatório
```

**Status:** ✅ Aprovado

---

### CT006 - CPF inválido

**Passos**

1. Acessar a tela de cadastro.
2. Informar e-mail.
3. Informar CPF inválido.
4. Informar nome e sobrenome.
5. Aceitar os termos.
6. Tentar concluir o cadastro.
7. Verificar a mensagem apresentada.

**Pré-condições**
- Formulário de cadastro aberto.

**Entrada**

```text
CPF: 11111111111
```

**Resultado esperado**

O sistema deve rejeitar o CPF informado.

**Resultado obtido**

A aplicação apresentou a validação de CPF inválido.

**Status:** ✅ Aprovado

---

### CT007 - E-mail em formato inválido

**Passos**

1. Acessar a tela de cadastro.
2. Informar e-mail em formato inválido.
3. Informar os demais dados necessários.
4. Aceitar os termos.
5. Tentar concluir o cadastro.
6. Verificar a validação exibida.

**Pré-condições**
- Formulário de cadastro aberto.

**Entrada**

```text
emailsemarroba.com
```

**Resultado esperado**

O formulário não deve aceitar o valor como um endereço de e-mail válido.

**Resultado obtido**

A aplicação apresentou a validação de formato inválido.

**Status:** ✅ Aprovado

---

### CT008 - Senha fora do padrão mínimo

**Passos**

1. Acessar a tela de cadastro.
2. Informar e-mail.
3. Informar nome.
4. Informar senha fora do padrão mínimo.
5. Aceitar os termos.
6. Tentar concluir o cadastro.
7. Verificar a mensagem apresentada.

**Pré-condições**
- Formulário de cadastro aberto.

**Entrada**

```text
Senha: 123
```

**Resultado esperado**

O sistema deve rejeitar a senha e apresentar a regra mínima.

**Resultado obtido**

Foi apresentada a mensagem:

```text
Ao menos 6 caracteres com letras e números
```

**Status:** ✅ Aprovado

### Evidência

![Testes de Cadastro](docs/evidencias/cadastro-testes.png?v=2)

---

## Busca de Produtos

### CT009 - Busca com termo válido

**Passos**

1. Acessar a página inicial.
2. Informar o termo "camiseta".
3. Executar a busca.
4. Verificar o termo pesquisado.
5. Verificar a listagem de produtos.

**Pré-condições**
- Página inicial acessível.
- Campo de busca disponível.

**Entrada**

```text
camiseta
```

**Resultado esperado**

O termo pesquisado deve ser apresentado e a listagem deve conter produtos.

**Resultado obtido**

A aplicação processou a busca, apresentou o termo pesquisado e retornou produtos.

**Status:** ✅ Aprovado

---

### CT010 - Busca por termo sem correspondência direta

**Passos**

1. Acessar a página inicial.
2. Informar o termo de teste.
3. Executar a busca.
4. Verificar o comportamento da aplicação.
5. Verificar a listagem apresentada.

**Pré-condições**
- Campo de busca disponível.

**Entrada**

```text
produtoautomatizadoinexistente987654
```

**Resultado esperado**

A aplicação deve tratar a consulta sem apresentar erro.

**Resultado obtido**

Mesmo utilizando um termo criado propositalmente para não corresponder diretamente a nenhum produto, a aplicação apresentou produtos na listagem.

O resultado mostra que a busca pode apresentar itens relacionados mesmo sem uma correspondência direta com o termo informado.

**Status:** ✅ Aprovado

---

### CT011 - Busca com campo vazio

**Passos**

1. Acessar a página inicial.
2. Manter o campo de busca vazio.
3. Acionar a busca.
4. Verificar a navegação realizada.
5. Verificar os resultados apresentados.

**Pré-condições**
- Campo de busca disponível.

**Entrada**

Campo vazio, representando o limite de zero caracteres.

**Resultado esperado**

A aplicação deve tratar a ação sem apresentar erro.

**Resultado obtido**

O site aceitou a busca vazia, navegou para:

```text
/b?Ntt=
```

e apresentou uma listagem de produtos.

**Status:** ✅ Aprovado

### Evidência

![Testes de Busca](docs/evidencias/busca-testes.png?v=2)

---

## Filtros

**Pré-condição geral**

Os testes partem de uma busca pelo termo:

```text
camiseta
```

### CT012 - Aplicar filtro de gênero masculino

**Passos**

1. Buscar o termo "camiseta".
2. Abrir o painel de filtros.
3. Selecionar o filtro Gênero.
4. Selecionar Masculino.
5. Aplicar os filtros.
6. Verificar os resultados retornados.

**Pré-condições**
- Busca realizada.
- Painel de filtros disponível.

**Ação**

```text
FILTRAR E ORDENAR
→ Gênero
→ Masculino
→ APLICAR
```

**Resultado esperado**

A listagem deve ser atualizada após a aplicação do filtro.

**Resultado obtido**

O filtro foi processado e a aplicação apresentou produtos após a atualização.

**Status:** ✅ Aprovado

---

### CT013 - Aplicar gênero e tamanho

**Passos**

1. Buscar o termo "camiseta".
2. Abrir os filtros.
3. Selecionar Masculino.
4. Selecionar tamanho G.
5. Aplicar os filtros.
6. Verificar a listagem apresentada.

**Pré-condições**
- Busca realizada.
- Painel de filtros disponível.

**Filtros**

```text
Gênero: Masculino
Tamanho: G
```

**Resultado esperado**

Os dois critérios devem ser aplicados simultaneamente.

**Resultado obtido**

A combinação de gênero e tamanho foi processada e a listagem apresentou produtos.

**Status:** ✅ Aprovado

---

### CT014 - Limpar filtros

**Passos**

1. Buscar o termo "camiseta".
2. Aplicar os filtros Masculino e G.
3. Reabrir o painel de filtros.
4. Selecionar LIMPAR FILTROS.
5. Verificar o retorno da listagem sem os filtros aplicados.

**Pré-condições**
- Filtros `Masculino` e `G` previamente aplicados.

**Ação**

```text
Reabrir filtros
→ LIMPAR FILTROS
```

**Resultado esperado**

Os filtros devem ser removidos e a listagem deve retornar ao estado sem os critérios selecionados.

**Resultado obtido**

Os filtros foram removidos e a listagem voltou a ser apresentada sem os critérios anteriormente aplicados.

**Status:** ✅ Aprovado

### Evidência

![Testes de Filtros](docs/evidencias/filtro-testes.png?v=2)

---

## Carrinho de Compras

**Pré-condição geral**

Os testes utilizam um produto encontrado pela busca de `camiseta`, selecionando um tamanho disponível antes da inclusão na sacola.

### CT015 - Adicionar produto ao carrinho

**Passos**

1. Buscar um produto.
2. Abrir o primeiro produto encontrado.
3. Selecionar um tamanho disponível.
4. Adicionar o produto à sacola.
5. Abrir a sacola.
6. Verificar a inclusão do item.

**Pré-condições**
- Produto disponível.
- Tamanho selecionável.

**Ação**

```text
Buscar produto
→ abrir produto
→ selecionar tamanho
→ adicionar à sacola
→ abrir a sacola
```

**Resultado esperado**

O produto deve ser adicionado à sacola.

**Resultado obtido**

O produto foi adicionado e a página `Minha Sacola` foi carregada.

**Status:** ✅ Aprovado

---

### CT016 - Alterar quantidade

**Passos**

1. Adicionar um produto à sacola.
2. Abrir a sacola.
3. Clicar no botão de aumento de quantidade.
4. Verificar a atualização do carrinho.

**Pré-condições**
- Produto presente na sacola.

**Ação**

Aumentar a quantidade do produto.

**Resultado esperado**

A quantidade deve ser alterada mantendo o usuário na sacola.

**Resultado obtido**

A operação foi processada e a aplicação permaneceu na página da sacola.

**Status:** ✅ Aprovado

---

### CT017 - Remover produto

**Passos**

1. Adicionar um produto à sacola.
2. Abrir a sacola.
3. Remover o item.
4. Verificar a mensagem de carrinho vazio.

**Pré-condições**
- Produto presente na sacola.

**Ação**

Remover o produto.

**Resultado esperado**

A sacola deve retornar ao estado vazio.

**Resultado obtido**

A aplicação apresentou:

```text
Sua sacola está vazia
```

**Status:** ✅ Aprovado

---

### CT018 - Aplicar cupom inválido

**Passos**

1. Adicionar um produto à sacola.
2. Abrir a sacola.
3. Informar um cupom inválido.
4. Clicar em OK.
5. Verificar a mensagem de erro apresentada.

**Pré-condições**
- Produto presente na sacola.
- Campo de cupom disponível.

**Entrada**

```text
RENNER2026
```

**Resultado esperado**

O cupom inválido deve ser rejeitado.

**Resultado obtido**

A aplicação apresentou:

```text
Cupom de desconto inválido
```

**Status:** ✅ Aprovado

### Evidência

![Testes de Carrinho](docs/evidencias/carrinho-testes.png?v=2)

---

## Recuperação de Senha

O fluxo identificado na aplicação utiliza CPF para iniciar a recuperação. A automação termina antes de acessar e-mail ou alterar efetivamente a senha.

### CT019 - Recuperação com CPF inválido

**Passos**

1. Abrir a tela de login.
2. Selecionar ESQUECI MINHA SENHA.
3. Informar CPF inválido.
4. Clicar em ENVIAR.
5. Verificar a mensagem retornada.

**Pré-condições**
- Usu0
``

**Resultado obtido**

CPF inválido!

**Status:** ✅ Aprovado

---

### CT020 - Solicitar recuperação de senha

**Passos**

1. Abrir a tela de login.
2. Selecionar ESQUECI MINHA SENHA.
3. Informar CPF aceito pelo formulário.
4. Clicar em ENVIAR.
5. Verificar a mensagem de confirmação apresentada.

**Pré-condições**

- Usuário não autenticado.
- Funcionalidade de recuperação de senha disponível.

**Resultado esperado**

O sistema deve processar a solicitação e apresentar o próximo estado do fluxo.

**Resultado obtido**

A aplicação informou que, caso exista uma conta associada aos dados informados, um link será enviado por e-mail para alteração da senha.

O sistema não confirma se existe uma conta associada ao CPF, evitando expor essa informação.

A automação é encerrada nessa etapa.

**Status:** ✅ Aprovado

### Evidência

![Testes de Recuperação de Senha](docs/evidencias/recuperacao-senha-testes.png?v=2)

---

# Resultados e Discussão

A suíte foi concluída com **20 casos de teste aprovados**, abrangendo seis funcionalidades do e-commerce Lojas Renner.

Além da validação funcional, foram realizadas otimizações para reduzir o tempo de execução sem transformar os testes em um fluxo dependente.

## Otimização do tempo de execução

A primeira versão da suíte levava aproximadamente **8 minutos e 33 segundos**.

Durante o desenvolvimento, foram realizadas três melhorias principais:

1. Remoção das esperas fixas de 5 segundos.
2. Reutilização do navegador dentro de cada classe de teste.
3. Execução paralela controlada entre classes.

### Comparação dos resultados

| Configuração | Tempo registrado | Resultado |
|---|---:|---|
| Versão inicial | 8min33s | 20/20 ✅ |
| Sem esperas fixas | ~6min | 20/20 ✅ |
| Navegador reutilizado por classe | 4min24s | 20/20 ✅ |
| Paralelismo 3 com limite de pool | **1min53s** | **20/20 ✅** |

A melhor execução registrada foi de **1min53s**, representando uma redução aproximada de **78% no tempo total** em relação à versão inicial.

O resultado foi alcançado mantendo os casos de teste independentes, reutilizando o navegador dentro de cada classe e permitindo a execução simultânea de até três classes.

Como o tempo pode variar conforme o ambiente e a resposta da aplicação, **1min53s representa a melhor execução registrada, não um tempo fixo garantido**.
### Sincronização

Inicialmente, alguns testes utilizavam esperas fixas de 5 segundos para aguardar a atualização da interface.

Essas chamadas foram removidas, priorizando condições reais de carregamento por meio de `WebDriverWait` e `ExpectedConditions`.

Assim, a automação continua quando o elemento ou estado necessário está disponível, sem aguardar obrigatoriamente um tempo fixo.

### Reutilização do navegador

A configuração inicial criava uma nova instância do Chrome para cada CT.

Após a otimização, o navegador passou a ser reutilizado dentro de cada classe de teste.

O funcionamento atual é:

```text
@BeforeAll
→ inicia o navegador

@BeforeEach
→ prepara o ambiente do CT

@Test
→ executa o caso de teste

@AfterEach
→ limpa o estado do navegador

@AfterAll
→ encerra o navegador
```

Entre os testes, são removidos cookies e dados de `localStorage` e `sessionStorage`.

Essa limpeza reduz a possibilidade de um cenário interferir no seguinte, embora o compartilhamento do navegador não ofereça exatamente o mesmo isolamento de uma sessão completamente nova.

### Execução paralela

O JUnit 5 foi configurado para executar até três classes de teste simultaneamente, mantendo os métodos de cada classe sequenciais.

Configuração utilizada no arquivo `junit-platform.properties`:

```properties
junit.jupiter.execution.parallel.enabled=true
junit.jupiter.execution.parallel.mode.default=same_thread
junit.jupiter.execution.parallel.mode.classes.default=concurrent
junit.jupiter.execution.parallel.config.strategy=fixed
junit.jupiter.execution.parallel.config.fixed.parallelism=3
junit.jupiter.execution.parallel.config.fixed.max-pool-size=3
```

Com essa configuração:

- até três classes podem executar simultaneamente;
- os testes de uma mesma classe continuam sequenciais;
- cada classe utiliza seu próprio navegador;
- os casos de teste permanecem independentes e podem ser executados individualmente;
- o pool de execução fica limitado a três threads.

Essa configuração apresentou o melhor resultado registrado, concluindo os **20 casos de teste em 1min53s**, sem falhas.

---

## Resultados observados

Além da aprovação dos 20 cenários, os testes permitiram identificar comportamentos importantes da aplicação.

### Busca por termo artificial

Mesmo utilizando um termo criado propositalmente para não corresponder diretamente a nenhum produto, a aplicação apresentou produtos na listagem.

Isso demonstra que a busca pode apresentar resultados alternativos mesmo sem correspondência direta com o texto informado.

### Busca com campo vazio

O sistema aceitou uma pesquisa com zero caracteres e apresentou uma listagem de produtos.

A aplicação navegou para:

```text
/b?Ntt=
```

sem apresentar erro técnico.

### Filtros

Foram validados:

- aplicação de filtro individual;
- combinação de gênero e tamanho;
- remoção dos critérios selecionados.

### Recuperação de senha

Foi identificado que o fluxo utiliza CPF.

Quando o CPF é aceito pelo formulário, a aplicação apresenta uma mensagem sobre o possível envio de um link por e-mail, sem confirmar se existe uma conta associada.

Esse comportamento evita revelar diretamente quais CPFs possuem cadastro.

### Estabilidade da automação

Durante o desenvolvimento, algumas execuções apresentaram falhas intermitentes quando o Chrome era minimizado.

Os mesmos testes passaram sem alteração de código quando executados mantendo o navegador aberto e maximizado.

Também foram observadas variações de tempo entre execuções com a mesma configuração de paralelismo.

Esses resultados demonstram que testes E2E podem ser influenciados por fatores como carregamento da página, sincronização, rede, recursos do computador e comportamento dinâmico da aplicação.

---

## Evidência da execução completa

![Execução dos 20 testes](docs/evidencias/execucao-20-testes.png)

A evidência apresenta a execução consolidada dos 20 casos de teste aprovados, demonstrando o funcionamento da suíte após as otimizações de desempenho.

---

## Execução

### IntelliJ IDEA

Para executar a suíte completa:

```text
src/test/java
→ tests
→ Run 'Tests in tests'
```

Também é possível executar individualmente qualquer classe ou CT.

### Maven

Com o Maven instalado e configurado no `PATH`:

```bash
mvn test
```

---

## Observações

- A suíte possui 20 casos de teste independentes.
- O navegador é reutilizado dentro de cada classe, com limpeza de estado entre os CTs.
- A execução paralela ocorre entre classes, mantendo os métodos de cada classe sequenciais.
- O projeto não implementa bypass do reCAPTCHA.
- O aviso `Unable to find CDP implementation matching 158` não impediu a conclusão dos testes.
- Como os testes utilizam uma aplicação real, alterações no site, catálogo, DOM, navegador ou tempo de resposta podem afetar futuras execuções.
- A taxa de aprovação de 100% refere-se aos 20 cenários definidos, não à cobertura total da aplicação.

---

## Autor

**Dionatan Henrique Santos de Castro**

Projeto desenvolvido para o **Projeto Científico FADERGS**.