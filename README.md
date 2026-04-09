# 🚀 PROJETO MAVEN + GITLAB CI/CD COMPLETO PARA EXERCÍCIO ACADEMICO

Este projeto demonstra um pipeline CI/CD no GitLab com Java e Maven.

## Instruções

1. **Copie para GitLab**: Faça push deste código para um projeto no GitLab
2. **Teste Falha**: Observe o pipeline falhar intencionalmente no stage de `test` devido à classe `CalculadoraTestFalha.java`
3. **Corrija**: Arrume ou remova o teste falho para que o build seja bem sucedido
4. **Deploy Manual**: Após corrigir os testes, o stage de `deploy` estará disponível apenas se estiver na branch `main` e será do tipo manual.

## Testando Localmente

Para rodar a compilação e testes localmente:

```bash
mvn clean compile
mvn test
```

A etapa de testes deve falhar devido a uma tentativa proposital de divisão por zero cujo resultado é esperado como 0.
