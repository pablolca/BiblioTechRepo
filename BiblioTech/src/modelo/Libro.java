package modelo;

import java.io.Serializable;

/**
 * Representa un libro en la biblioteca.
 * 
 * @Author Pablo Leon Cabezas
 */
public class Libro implements Serializable, Prestable {

	private String isbn;
	private String titulo;
	private String autor;
	private boolean prestado;

	public Libro(String isbn, String titulo, String autor) {
		this.setIsbn(isbn);
		this.setTitulo(titulo);
		this.setAutor(autor);
		this.setPrestado(false);
	}

	@Override
	public void prestar() {
		this.setPrestado(true);
	}

	@Override
	public void devolver() {
		this.setPrestado(false);
	}

	@Override
	public String toString() {
		return String.format("%-13s | %-30s | %-20s | %s", getIsbn(), getTitulo(), getAutor(), isPrestado() ? "Prestado" : "Disponible");
	}

	private boolean isPrestado() {
		return prestado;
	}

	private void setPrestado(boolean prestado) {
		this.prestado = prestado;
	}

	private String getAutor() {
		return autor;
	}

	private void setAutor(String autor) {
		this.autor = autor;
	}

	private String getTitulo() {
		return titulo;
	}

	private void setTitulo(String titulo) {
		this.titulo = titulo;
	}

	String getIsbn() {
		return isbn;
	}

	private void setIsbn(String isbn) {
		this.isbn = isbn;
	}
}