numero_um = int(input('Digite um número: '))
numero_dois = int(input('Digite outro número: '))

while True:
    operador = input('Digite o operador desejado (ex. +, -, *, /): ')

    if operador == '+':
        print(numero_um + numero_dois)
        break
    elif operador == '-':
        print(numero_um - numero_dois)
        break
    elif operador == '*':
        print(numero_um * numero_dois)
        break
    elif operador == '/':
        if numero_dois != 0:
            print(numero_um / numero_dois)
        else:
            print("Não é possível dividir por zero!")
        break
    else:
        print('Operador inválido. Tente novamente.')