package br.com.rpatetti;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertTrue;

import org.junit.Test;

import br.com.rpatetti.dao.ClienteDAO;
import br.com.rpatetti.dao.IClienteDAO;
import br.com.rpatetti.domain.Cliente;

public class ClienteTest {

    @Test
    public void cadastrarTest() throws Exception {
        IClienteDAO dao = new ClienteDAO();

        Cliente cliente = new Cliente();
        cliente.setCodigo("01");
        cliente.setNome("Rafael Rodrigues");

        Integer qtd = dao.cadastrar(cliente);
        assertTrue(qtd == 1);

        Cliente clienteBD = dao.consultar(cliente.getCodigo());
        assertNotNull(clienteBD);
        assertNotNull(clienteBD.getId());
        assertEquals(cliente.getCodigo(), clienteBD.getCodigo());
        assertEquals(cliente.getNome(), clienteBD.getNome());

        // Atualizar nome do cliente
        clienteBD.setNome("Rafael R.");
        Integer qtdUpdate = ((ClienteDAO) dao).atualizar(clienteBD);
        assertTrue(qtdUpdate == 1);

        Cliente clienteAtualizado = dao.consultar(cliente.getCodigo());
        assertEquals("Rafael R.", clienteAtualizado.getNome());

        Integer qtdDel = dao.excluir(clienteBD);
        assertNotNull(qtdDel);
    }
}
