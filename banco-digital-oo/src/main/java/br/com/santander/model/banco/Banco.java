package br.com.santander.model.banco;

import java.util.List;

import br.com.santander.model.conta.Conta;
import lombok.Data;

@Data
public class Banco {
	private String nome;
	private List<Conta> contas;
}
