import csv
import random

def gerar_cpf():
    return f"{random.randint(100,999)}.{random.randint(100,999)}.{random.randint(100,999)}-{random.randint(10,99)}"

def gerar_csv():
    with open("dados_sensiveis.csv", "w", newline="", encoding="utf-8") as f:
        writer = csv.writer(f)
        writer.writerow(["id", "nome", "cpf", "email", "telefone", "saldo_bancario"])

        nomes = ["Ana Silva", "Carlos Pereira", "João Alves", "Maria Souza", "Pedro Lima"]
        for i in range(1, 6):
            nome = random.choice(nomes)
            cpf = gerar_cpf()
            email = nome.lower().replace(" ", ".") + "@gmail.com"
            telefone = f"(11) 9{random.randint(4000,9999)}-{random.randint(1000,9999)}"
            saldo = round(random.uniform(1000, 10000), 2)
            writer.writerow([i, nome, cpf, email, telefone, saldo])

gerar_csv()
print("Arquivo gerado: dados_sensiveis.csv")
