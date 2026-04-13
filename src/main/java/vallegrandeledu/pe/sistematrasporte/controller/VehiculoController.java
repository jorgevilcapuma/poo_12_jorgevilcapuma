package vallegrandeledu.pe.sistematrasporte.controller;

import vallegrandeledu.pe.sistematrasporte.model.Vehicular;

import java.util.ArrayList;
import java.util.List;

public class VehiculoController {

    private List<Vehicular> lista = new ArrayList<>();

    public void agregar(Vehicular v) {
        lista.add(v);
    }

    public void eliminar(int index) {
        if (index >= 0 && index < lista.size()) {
            lista.remove(index);
        }
    }

    public void editar(int index, String marca, String modelo) {
        if (index >= 0 && index < lista.size()) {
            Vehicular v = lista.get(index);
            v.setMarca(marca);
            v.setModelo(modelo);
        }
    }

    public List<Vehicular> getLista() {
        return lista;
    }
}