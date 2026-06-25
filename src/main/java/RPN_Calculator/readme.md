# UPN-Taschenrechner(Reverse Polish Notation)

## Projektbeschreibung
- Die Berechnung erfolgt durch Umwandlung eines Infix-Ausdrucks in die **Postfix-Notation (UPN/RPN)** mittels des **Shunting-Yard-Algorithmus**. 
- Auswertung des erzeugten UPN-Ausdrucks mithilfe eines **Stacks (LIFO-Prinzip)**. 
- ArithmeticToken Enum enthält die folgenden Operatoren:`+`, `-`, `*`, `/`, `(`, `)` 
- Implementiert einen generischen Stack und enthält folgende Methoden:`push()`,`pop()`,`peek()`,`count()`,`isEmpty()`

## Ablaufdiagramm des UPN-Algorithmus

![Flowchart](UPN-drawio.png)
