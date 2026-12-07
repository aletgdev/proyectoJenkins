/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */

import static es.alejandrotg.pruebasunitarias.PruebasUnitarias.dia_laboral;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 *
 * @author aleja
 */
public class PruebaUnitaria {
    
    public PruebaUnitaria() {
    }

    @Test
    void lunes() {
        assertEquals(dia_laboral("Lunes"), true);
        assertEquals(dia_laboral("lunes"), false);
        assertEquals(dia_laboral("lUnEs"), false);
    }
    @Test
    void martes(){
        assertEquals(dia_laboral("Martes"), true);
        assertEquals(dia_laboral("martes"), false);
        assertEquals(dia_laboral("mArTES"), false);
    }
    @Test
    void miercoles(){
        assertEquals(dia_laboral("Miercoles"), true);
        assertEquals(dia_laboral("miercoles"), false);
        assertEquals(dia_laboral("MIERcoles"), false);
    }
    @Test
    void jueves(){
        assertEquals(dia_laboral("Jueves"), true);
        assertEquals(dia_laboral("jueves"), false);
        assertEquals(dia_laboral("JUEves"), false);
    }
    @Test
    void viernes(){
        assertEquals(dia_laboral("Viernes"), true);
        assertEquals(dia_laboral("viernes"), false);
        assertEquals(dia_laboral("vIeRNeS"), false);
    }
    @Test
    void sabado(){
        assertEquals(dia_laboral("Sabado"), false);
        assertEquals(dia_laboral("sabado"), false);
        assertEquals(dia_laboral("SaBaDO"), false);
    }
    @Test
    void domingo(){
        assertEquals(dia_laboral("Domingo"), false);
        assertEquals(dia_laboral("domingo"), false);
        assertEquals(dia_laboral("DOMinGO"), false);
    }
}
