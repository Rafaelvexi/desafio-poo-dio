import br.com.dio.desafio.dominio.Curso;
import br.com.dio.desafio.dominio.Mentoria;

import java.awt.*;
import java.time.LocalDate;

public class Main {
    public static void main(String[] args) {


        Curso curso1 = new Curso();
        curso1.setTitulo("java");
        curso1.setDescricao("curso de java");
        curso1.setCargaHoraria(8);

        Curso curso2 = new Curso();
        curso1.setTitulo("php");
        curso1.setDescricao("curso de php");
        curso1.setCargaHoraria(9);

        Curso curso4 = new Curso();
        curso1.setTitulo("python");
        curso1.setDescricao("curso de python");
        curso1.setCargaHoraria(6);

        Mentoria mentoria = new Mentoria();
        mentoria.setTitulo("mentoria de java");
        mentoria.setDescricao("mentoria de java avançado");
        mentoria.setData(LocalDate.now());

        System.out.println(curso1.toString());
        System.out.println(curso2.toString());
        System.out.println(curso4.toString());
        System.out.println(mentoria.toString());
    }
}
