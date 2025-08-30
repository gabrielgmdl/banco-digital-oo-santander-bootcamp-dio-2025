package br.com.santander;

import java.util.ArrayList;
import java.util.List;

import br.com.santander.model.banco.Banco;
import br.com.santander.model.cliente.Cliente;
import br.com.santander.model.conta.Conta;
import br.com.santander.model.conta.ContaCorrente;
import br.com.santander.model.conta.ContaPoupanca;

public class Main {

	public static void main(String[] args) {
		List<Conta> contasSantander = new ArrayList<>();
		Banco santander = new Banco();
		santander.setNome("Santander");
		santander.setContas(contasSantander);

		Cliente gabriel = new Cliente();
		gabriel.setNome("Gabriel");

		Conta cc = new ContaCorrente(gabriel);
		Conta poupanca = new ContaPoupanca(gabriel);

		cc.depositar(15000);
		cc.transferir(3000, poupanca);

		cc.imprimirExtrato();
		poupanca.imprimirExtrato();

		contasSantander.add(cc);
		contasSantander.add(poupanca);

		System.out.println("=== Banco ===");
		System.out.println(santander);
	}

}
