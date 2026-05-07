package fatec.ads.loja;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

@Repository
public interface ClienteRepository extends JpaRepository<Cliente, Integer> {

    @Query(value = "select * from cliente", nativeQuery = true)
    public List<Cliente> retornaVitrine();

    @Query(value = "select * from cliente where nome like ?1", nativeQuery = true)
    public List<Cliente> fazBusca(String termo);


}
