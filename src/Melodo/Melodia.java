package Melodo;

import java.util.Objects;

public class Melodia {
private String nombre;
private String Compositor;
private int año;
private String genero;
private String cantante;
private  double precio;
private String formato;

    public Melodia() {
    }

    public Melodia(String nombre, String compositor, int año, String genero, String cantante, double precio, String formato) {
        this.nombre = nombre;
        this.Compositor = compositor;
        this.año=año;
        this.genero=genero;
        this.cantante=cantante;
        this.precio=precio;
        this.formato=formato;
    }
@Override
public boolean equals(Object obj){
        if(this==obj){
            return true;
        }if(obj==null){
            return false;
    } if (getClass()!=obj.getClass()){
            return false;
    }
        final Melodia other = (Melodia) obj;
        if(this.año != other.año){
            return false;
    }if(!Objects.equals(this.nombre, other.nombre)){
            return false;
    }
    return Objects.equals(this.Compositor,other.Compositor);
}
    public String getNombre() {

        return nombre;
    }

    public void setNombre(String nombre) {

        this.nombre = nombre;
    }

    public  String getCompositor() {

        return Compositor;
    }

    public void setCompositor(String compositor) {

        Compositor = compositor;
    }

    public int getAño() {

        return año;
    }

    public void setAño(int año) {

        this.año = año;
    }

    public String getGenero() {

        return genero;
    }

    public void setGenero(String genero) {

        this.genero = genero;
    }

    public String getCantante() {

        return cantante;
    }

    public void setCantante(String cantante) {

        this.cantante = cantante;
    }

    public double getPrecio() {

        return precio;
    }

    public void setPrecio(double precio) {

        this.precio = precio;
    }

    public String getFormato() {

        return formato;
    }

    public void setFormato(String formato) {

        this.formato = formato;
    }

    @Override
    public String toString() {
        return " nombre:" + nombre
                + " Compositor:" + Compositor
                + " Año:" + año + " Genero:" + genero
                + " Cantante:" + cantante + " Precio:" + precio
                + " Formato:" + formato;
    }
}
