package projetospring.produtosapi.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import projetospring.produtosapi.model.Produto;

import java.util.List;

public interface ProdutoRepository  extends JpaRepository<Produto,String> {
    List<Produto> findByNome(String nome);

}
