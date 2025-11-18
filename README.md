# Proffy Mobile - Implementação de Componente Reutilizável

Este repositório é um fork do projeto Proffy Mobile e contém a solução para o trabalho de desenvolvimento de um componente de tela de conclusão genérico e reutilizável.

Funcionalidade Implementada: FinallyActivity

O objetivo foi criar uma Activity genérica chamada FinallyActivity, capaz de ser usada em múltiplos fluxos de sucesso, minimizando a repetição de código.

Principais Entregáveis

- Componente Reutilizável (FinallyActivity): Activity genérica que recebe title, subtitle e buttonText via Intent Extras para personalização dinâmica.
- Layout (activity_finally.xml): Implementação visual fiel ao design Proffy (fundo roxo, ícone de check verde, botão de ação com estilo Material e cantos arredondados).
- Integração de Fluxo e Avaliação: O componente foi integrado com sucesso, garantindo que o botão de ação em ambas as telas redirecione o usuário corretamente para a LoginActivity.
    - Fluxo de Cadastro (em RegisterStepTwoActivity).
    - Fluxo de Esqueci a Senha (em ForgotActivity).

## Integrantes do Grupo
Daniel
Saulo
Alessandra
Augusto
Richard

Como Rodar o Projeto

1. Clone este repositório.
2. Abra no Android Studio.
3. Execute a aplicação.
4. Para testar o novo componente, navegue até a última etapa do Cadastro ou finalize o fluxo de Esqueci a Senha.
