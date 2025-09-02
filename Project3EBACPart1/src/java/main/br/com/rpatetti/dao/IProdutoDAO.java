package br.com.rpatetti.dao;

import br.com.rpatetti.domain.Produto;

public interface IProdutoDAO {
    Integer cadastrar(Produto produto) throws Exception;
    Produto consultar(String codigo) throws Exception;
    Integer atualizar(Produto produto) throws Exception;
    Integer excluir(Produto produto) throws Exception;
}
