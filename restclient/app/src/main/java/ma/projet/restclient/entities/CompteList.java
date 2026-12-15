package ma.projet.restclient.entities;

import org.simpleframework.xml.ElementList;
import org.simpleframework.xml.Root;

import java.util.List;

@Root(name = "List", strict = false)
public class CompteList {
    // required = false : une liste vide (<List/>) est acceptée
    @ElementList(inline = true, entry = "item", required = false)
    private List<Compte> comptes;

    public List<Compte> getComptes() {
        return comptes;
    }

    public void setComptes(List<Compte> comptes) {
        this.comptes = comptes;
    }
}
