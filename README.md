# 🛒 App Compras - Sistema Simples de Compras Mobile

## 📱 Descrição do Projeto

O App Compras é um aplicativo Android desenvolvido em Java no Android Studio que simula um sistema simples de compras de supermercado.

O aplicativo permite que o usuário selecione produtos utilizando CheckBox e, ao clicar no botão de cálculo, o sistema exibe o valor total da compra em uma caixa de diálogo.

O projeto foi desenvolvido como atividade prática da disciplina de Desenvolvimento Mobile utilizando Android Studio e componentes básicos de interface gráfica.

---

# 🚀 Funcionalidades

✅ Seleção de produtos através de CheckBox

✅ Cálculo automático do valor total da compra

✅ Exibição do total utilizando AlertDialog

✅ Interface simples e intuitiva

✅ Uso de componentes gráficos básicos do Android

✅ Layout responsivo

✅ Cálculo em tempo real após clique no botão

---

# 🛍️ Produtos Disponíveis

| Produto | Valor |
|---|---|
| 🍚 Arroz | R$ 2,69 |
| 🥛 Leite | R$ 5,00 |
| 🥩 Carne | R$ 10,00 |
| 🫘 Feijão | R$ 2,30 |
| 🥤 Refrigerante Coca-Cola | R$ 2,00 |

---

# 📲 Funcionamento do Aplicativo

O usuário marca os produtos desejados utilizando os CheckBox disponíveis na tela.

Ao clicar no botão:

```text
CALCULAR TOTAL

O aplicativo:

verifica quais produtos foram selecionados
soma os valores
exibe o valor total da compra em uma janela de aviso
🧮 Lógica do Sistema
Exemplo de Funcionamento
Produtos Selecionados

✔ Arroz → R$ 2,69

✔ Carne → R$ 10,00

✔ Coca-Cola → R$ 2,00

Resultado
Valor Total = 2,69 + 10,00 + 2,00
Total = R$ 14,69
🖥️ Interface do Aplicativo
Componentes Utilizados
TextView

Utilizado para títulos e textos informativos.

CheckBox

Utilizado para seleção dos produtos.

Button

Utilizado para executar o cálculo do valor total.

AlertDialog

Utilizado para exibir o valor final da compra.

🛠️ Tecnologias Utilizadas
Tecnologia	Utilização
Java	Lógica da aplicação
XML	Interface gráfica
Android Studio	Desenvolvimento
AlertDialog	Exibição dos resultados
Android SDK	Plataforma Mobile
📂 Estrutura do Projeto
AppCompras/

│
├── app/

│   ├── java/br/ulbra/aplicaoessimplesdecompras/

│   │   └── MainActivity.java

│   │
│   ├── res/

│   │   ├── layout/

│   │   │   └── activity_main.xml

│   │   │
│   │   └── values/

│   │       └── strings.xml

│
├── AndroidManifest.xml

│
├── build.gradle

│
└── README.md

✅ Requisitos Funcionais

✔ Selecionar produtos

✔ Calcular valor total

✔ Mostrar resultado da compra

✔ Interface simples e organizada

✔ Funcionamento correto dos CheckBox

✔ Exibição do AlertDialog

▶️ Como Executar o Projeto
Requisitos
Android Studio
Java JDK
Emulador Android ou celular físico
Passos
Abra o Android Studio
Clique em:
Open Project
Selecione a pasta do projeto
Aguarde o Gradle sincronizar
Execute o aplicativo clicando em:
Run ▶
Escolha um dispositivo Android ou emulador
📸 Exemplo de Uso
Usuário seleciona:

✅ Arroz

✅ Feijão

✅ Leite

Resultado exibido:
Valor total da compra: R$ 9,99
📚 Conceitos Trabalhados

Durante o desenvolvimento deste projeto foram utilizados conceitos importantes de Android:

Componentes gráficos
Eventos de clique
CheckBox
AlertDialog
Manipulação de valores numéricos
Estruturas condicionais
Programação orientada a eventos
Interface gráfica em XML
👨‍💻 Autor

Desenvolvido por Vitória Gabriela Fernandes da Luz
