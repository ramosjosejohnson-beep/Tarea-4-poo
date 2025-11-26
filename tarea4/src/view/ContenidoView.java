package view;

import model.ContenidoAudiovisual;
import java.util.List;

public class ContenidoView {

    public void mostrarMensaje(String msg) {
        System.out.println(msg);
    }

    public void mostrarLista(List<ContenidoAudiovisual> lista) {
        for (ContenidoAudiovisual c : lista) {
            System.out.println(c);
        }
    }
}
