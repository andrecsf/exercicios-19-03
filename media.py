nota_um = int(input("Digite a primeira nota (0 a 10): "))
nota_dois = int(input("Digite a segunda nota (0 a 10): "))
nota_tres = int(input("Digite a terceira nota (0 a 10): "))

if (0 <= nota_um <= 10) and (0 <= nota_dois <= 10) and (0 <= nota_tres <= 10):

    media = (nota_um + nota_dois + nota_tres) / 3 

    if media >= 7:
        print(f"Você foi aprovado com média {media:.2f}")
    elif media >= 5:
        print(f"Você está em recuperação com média {media:.2f}")
    else:
        print(f"Você está reprovado com média {media:.2f}")

else:
    print("Erro: As notas devem estar entre 0 e 10!")