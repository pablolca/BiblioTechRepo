package modelo;

import java.io.*;

/**
 * Gestiona el catálogo de libros.
 * 
 * @Author Pablo Leon Cabezas
 */
public class Biblioteca implements Serializable {
	private static final String ERROR_CRITICO_AL_ACCEDER_AL_CATALOGO = "Error crítico al acceder al catálogo";
	private static final long serialVersionUID = 1L;
	private String nombreBiblio;
	private final Libro[] catalogo;
	private int numLibros;
	private static final int MAX_LIBROS = 100;

	public Biblioteca(String nombre) {
		this.nombreBiblio = nombre;
		catalogo = new Libro[MAX_LIBROS];
		this.numLibros = 0;
	}

	public void guardarEstado(String ruta) throws IOException {
		try (ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream(ruta))) {
			out.writeObject(this);
		} catch (IOException e) {
			throw new IOException(ERROR_CRITICO_AL_ACCEDER_AL_CATALOGO); // Literal repetido
		}
	}

	public static Biblioteca cargarEstado(String ruta) throws IOException, ClassNotFoundException {
		try (ObjectInputStream in = new ObjectInputStream(new FileInputStream(ruta))) {
			return (Biblioteca) in.readObject();
		} catch (IOException e) {
			throw new IOException(ERROR_CRITICO_AL_ACCEDER_AL_CATALOGO); // Literal repetido
		}
	}

	public boolean agregarLibro(String isbn, String titulo, String autor) {
		if (this.numLibros >= MAX_LIBROS)
			return false;
		this.catalogo[numLibros] = new Libro(isbn, titulo, autor);
		numLibros++;
		return true;
	}

	public void prestarLibro(String isbn) {
		Libro l = buscarPorISBN(isbn);
		if (l != null)
			l.prestar();
	}

	public void devolverLibro(String isbn) {
		Libro l = buscarPorISBN(isbn);
		if (l != null)
			l.devolver();
	}

	public boolean existeLibro(String isbn) {
		return (buscarPorISBN(isbn) != null);
	}

	private Libro buscarPorISBN(String isbn) {
		for (int i = 0; i < this.numLibros; i++) {
			if (catalogo[i].getIsbn().equals(isbn))
				return catalogo[i];
		}
		return null;
	}

	public String mostrarCatalogo() {
		StringBuilder sb = new StringBuilder();
		for (int i = 0; i < this.numLibros; i++)
			sb.append(catalogo[i].toString()).append("\n");
		return sb.toString();
	}

	public String getNombreBiblio() {
		return nombreBiblio;
	}

	public void setNombreBiblio(String n) {
		this.nombreBiblio = n;
	}
}