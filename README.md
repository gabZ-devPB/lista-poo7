Exercícios

1.
    Throwable: classe principal das exceções e erros.

    Exception: representa situações que podem ser tratadas pelo programa.

    RuntimeException: exceções que acontecem durante a execução, geralmente por erros de programação.

    Error: representa erros graves da JVM, como falta de memória.

2. 
  É um recurso que fecha automaticamente arquivos e outros recursos ao terminar o bloco try.
  É utilizado principalmente para trabalhar com arquivos e conexões
  As interfaces compatíveis são AutoCloseable e Closeable.

3. 
Permite tratar diferentes exceções em um único bloco catch, evitando repetição de código
O principal cuidado é não utilizar exceções que possuem relação de herança entre si no mesmo catch.
