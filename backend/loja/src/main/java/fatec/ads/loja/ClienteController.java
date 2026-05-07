package fatec.ads.loja;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.PutMapping;


@RestController
@CrossOrigin
public class ClienteController {
    
    @Autowired
    ClienteRepository bd;
    
    @GetMapping("/cliente/{id}")
    public Cliente carregar(@PathVariable int id){
        if(bd.existsById(id)) {
            return bd.findById(id).get();
        }else {
            return new Cliente();
        }
    }

    @PostMapping("/cliente")
    public String gravar(@RequestBody Cliente novo){
    
        bd.save(novo);
        return "Cliente gravado com sucesso";
        
    }

    @GetMapping("/cliente")
    public List<Cliente> lista(){
        return bd.findAll();
    }

     @PutMapping("/cliente")
    public String alterar(@RequestBody Cliente obj){
        if(bd.existsById(obj.getId())){
            bd.save(obj);
            return "Produto alterado com sucesso!";
        } else {
            return "Produto não encontrado";
        }
    }

    @DeleteMapping("/cliente/{id}")
    public String remover(@PathVariable("id") int codigo){
        if(bd.existsById(codigo)){
            bd.deleteById(codigo);
            return "Cliente removido com sucesso!";
        } else {
            return "Cliente não encontrado!";
        }
    }

    @GetMapping("/cliente/vitrine")
    public List<Cliente> retornaVitrine(){
        return bd.retornaVitrine();
    }

    
    @GetMapping("/cliente/busca/{termo}")
    public List<Cliente> fazBusca(@PathVariable("termo") String termo){
        return bd.fazBusca("%" + termo + "%");
    }


}
