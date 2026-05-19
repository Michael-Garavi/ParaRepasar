import java.util.ArrayList;

public class GestionPeliculas {
    private ArrayList<Pelicula> peliculas;

    public GestionPeliculas() {
        peliculas = new ArrayList<>();
        precargarPeliculas();
    }

    public ArrayList<Pelicula> getPeliculas() {
        return peliculas;
    }

    public boolean agregarPelicula(Pelicula pelicula) {
        for (Pelicula p : peliculas) {
            if (p.getCodigo() == pelicula.getCodigo()) {
                return false;
            }
        }
        peliculas.add(pelicula);
        return true;
    }

    public Pelicula buscarPorTituloSecuencial(String titulo) {
        for (Pelicula p : peliculas) {
            if (p.getTitulo().equalsIgnoreCase(titulo)) {
                return p;
            }
        }
        return null;
    }

    public Pelicula buscarPorCodigoBinario(int codigo) {
        for (Pelicula p : peliculas) {
            if (p.getCodigo() == codigo) {
                return p;
            }

        }
        return null;
    }

    public Pelicula buscarMejorCalificadaRecursivo(int indice) {
        if (indice == peliculas.size() - 1) {
            return peliculas.get(indice);
        }
        Pelicula mejorResto = buscarMejorCalificadaRecursivo(indice + 1);
        if (peliculas.get(indice).getCalificacion() > mejorResto.getCalificacion()) {
            return peliculas.get(indice);
        } else {
            return mejorResto;
        }

    }

    public int contarPorGeneroRecursivo(String genero, int indice) {
        if (indice == peliculas.size()) {
            return 0;
        }
        int count = peliculas.get(indice).getGenero().equalsIgnoreCase(genero) ? 1 : 0;
        return count + contarPorGeneroRecursivo(genero, indice + 1);
    }


    public ArrayList<Pelicula> ordenarPorCalificacionDescendente() {
        ArrayList<Pelicula> ordenadas = new ArrayList<>(peliculas);
        for (int i = 1; i < ordenadas.size(); i++) {
            Pelicula actual = ordenadas.get(i);
            int j = i - 1;
            while (j >= 0 && ordenadas.get(j).getCalificacion() < actual.getCalificacion()) {
                ordenadas.set(j + 1, ordenadas.get(j));
                j--;
            }
            ordenadas.set(j + 1, actual);
        }
        return ordenadas;
    }

    public ArrayList<Pelicula> ordenarPorGeneroAscendente() {
        ArrayList<Pelicula> ordenadas = new ArrayList<>(peliculas);
        int n = ordenadas.size();
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                if (ordenadas.get(j).getGenero().compareTo(ordenadas.get(j + 1).getGenero()) > 0) {
                    Pelicula temp = ordenadas.get(j);
                    ordenadas.set(j, ordenadas.get(j + 1));
                    ordenadas.set(j + 1, temp);
                }
            }
        }
        return ordenadas;
    }

    public double sumaCalificacionesPorGeneroRecursiva(String genero, int indice) {
        if (indice == peliculas.size()) {
            return 0;
        }
        double suma = peliculas.get(indice).getGenero().equalsIgnoreCase(genero) ? peliculas.get(indice).getCalificacion() : 0;
        return suma + sumaCalificacionesPorGeneroRecursiva(genero, indice + 1);
    }


    private void precargarPeliculas() {
        peliculas.add(new Pelicula(101, "Interstellar", "Ciencia ficción", 9.5));
        peliculas.add(new Pelicula(102, "Coco", "Animación", 8.9));
        peliculas.add(new Pelicula(103, "Titanic", "Drama", 8.0));
        peliculas.add(new Pelicula(104, "Inception", "Acción", 9.2));
        peliculas.add(new Pelicula(105, "Avatar", "Ciencia ficción", 8.7));
    }

    
}
