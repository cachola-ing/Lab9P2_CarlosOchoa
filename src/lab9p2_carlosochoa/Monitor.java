/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lab9p2_carlosochoa;

import java.util.ArrayList;

/**
 *
 * @author USUARIO
 */
public class Monitor {
    private ArrayList<Estudiante> estudiantes = new ArrayList<>();

    public Monitor() {
    }

    public ArrayList<Estudiante> getEstudiantes() {
        return estudiantes;
    }

    public void setEstudiantes(ArrayList<Estudiante> estudiantes) {
        this.estudiantes = estudiantes;
    }
    
    public void cargarEstudiantes() {
        estudiantes.add(new Estudiante("12441307", "Diego Madrid", "Activo"));
        estudiantes.add(new Estudiante("12441082", "Raihane Lopez", "Inactivo"));
        estudiantes.add(new Estudiante("12441019", "Joana Hernandez", "Activo"));
        estudiantes.add(new Estudiante("12541431", "Jimena Calix", "Inactivo"));
        estudiantes.add(new Estudiante("12541056", "Amanda Galdamez", "Inactivo"));
    }
    public Estudiante buscarEstudiante(String id){
        for (Estudiante estudiante : estudiantes) {
            if(estudiante.getId().equals(id)){
                return estudiante;
            }
            
        }
        return null;
    }
    
    public void agrgarEstudiantes(Estudiante estudiante){
        estudiantes.add(estudiante);
    } 
    
    public void eliminarEstudantes(String id){
        Estudiante estudiante = buscarEstudiante(id);
        
        if(estudiante!= null){
            estudiantes.remove(estudiante);
        }
        
    }
}
