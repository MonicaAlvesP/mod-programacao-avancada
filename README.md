# Programação Avançada | Unicesumar

Coleção de módulos em Java que modelam domínios simples com **Programação Orientada a Objetos**: classes, encapsulamento, herança e polimorfismo. Cada pacote é independente e pode ser executado isoladamente.

## Stack

- Java (sem dependências externas)
- Compilação via `javac` / execução via `java`

## Estrutura

```
src/
├── cadastro/       # Pessoa
├── geometria/      # Retangulo
├── banking/        # ContaBancaria
├── catalog/        # Produto
├── rh/             # Funcionario, Gerente
└── transport/      # Veiculo, Carro, Bicicleta
```

## Como rodar

```bash
# compilar tudo
javac -d out src/cadastro/*.java src/geometria/*.java src/banking/*.java src/catalog/*.java src/rh/*.java src/transport/*.java

# executar cada módulo
java -cp out cadastro.Pessoa
java -cp out geometria.Retangulo
java -cp out banking.ContaBancaria
java -cp out catalog.Produto
java -cp out rh.Main
java -cp out transport.Main
```

## Módulos

### Cadastro — `Pessoa`

Representa uma pessoa com dados básicos de identificação.

| Campo   | Tipo   |
|---------|--------|
| `nome`  | String |
| `idade` | int    |
| `cidade`| String |

**Comportamento:** instanciar e exibir os dados no console.

---

### Geometria — `Retangulo`

Calcula área a partir de dimensões.

| Campo     | Tipo   |
|-----------|--------|
| `largura` | double |
| `altura`  | double |

| Método            | Retorno | Regra                          |
|-------------------|---------|--------------------------------|
| `calcularArea()`  | double  | `largura * altura`             |

---

### Banking — `ContaBancaria`

Conta corrente simplificada com saldo mutável.

| Campo     | Tipo   |
|-----------|--------|
| `titular` | String |
| `saldo`   | double |

| Método                    | Efeito                              |
|---------------------------|-------------------------------------|
| `depositar(double valor)` | Incrementa `saldo`                  |
| `sacar(double valor)`     | Decrementa `saldo`                  |
| `exibirSaldo()`           | Imprime o saldo atual no console    |

---

### Catalog — `Produto`

Item de catálogo com estado encapsulado.

| Campo   | Tipo   | Visibilidade |
|---------|--------|--------------|
| `nome`  | String | `private`    |
| `preco` | double | `private`    |

Acesso somente via getters e setters. Exibição das informações após definição dos valores.

---

### RH — `Funcionario` e `Gerente`

Cálculo de bônus por cargo, com polimorfismo em `calcularBonus()`.

**`Funcionario`**

| Campo     | Tipo   |
|-----------|--------|
| `nome`    | String |
| `salario` | double |

```
calcularBonus() → salario * 0.10
```

**`Gerente`** (estende `Funcionario`)

```
calcularBonus() → salario * 0.20   // sobrescrita
```

Referência polimórfica: tratar `Funcionario` e `Gerente` pelo mesmo contrato e exibir o bônus de cada instância.

---

### Transport — `Veiculo`, `Carro`, `Bicicleta`

Hierarquia de deslocamento com comportamento especializado em `mover()`.

| Classe      | `mover()` imprime                                      |
|-------------|--------------------------------------------------------|
| `Carro`     | `O carro está se movendo rapidamente`                  |
| `Bicicleta` | `A bicicleta está se movendo lentamente`               |

Chamada polimórfica via referência `Veiculo` para `Carro` e `Bicicleta`.

## Princípios aplicados

| Módulo    | POO                                      |
|-----------|------------------------------------------|
| cadastro  | classe, objeto, atributos                |
| geometria | métodos de instância                     |
| banking   | construtor, estado mutável               |
| catalog   | encapsulamento                           |
| rh        | herança, `@Override`, polimorfismo     |
| transport | herança, `@Override`, polimorfismo     |

---
<br />
<div align="center">
  <a href="https://github.com/MonicaAlvesP">
    <img src="https://avatars.githubusercontent.com/u/92680257?v=4" width="110" alt="Mônica Alves" style="border-radius: 50%;" />
  </a>

  <h3>Mônica Alves</h3>
  <p>Desenvolvedora Full Stack · ADS</p>

  <a href="https://www.linkedin.com/in/monica-alves-dev/">
    <img src="https://img.shields.io/badge/LinkedIn-monica--alves--dev-0A66C2?style=for-the-badge&logo=linkedin&logoColor=white" alt="LinkedIn" />
  </a>

  <br />
  <sub>Feito com ☕ e Java</sub>

</div>

