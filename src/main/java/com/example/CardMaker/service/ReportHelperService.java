package com.example.CardMaker.service;

import java.awt.Desktop;
import java.io.File;
import net.sf.jasperreports.engine.*;
import net.sf.jasperreports.view.JasperViewer;

import java.sql.Connection;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Date;
import java.util.HashMap;
import net.sf.jasperreports.engine.util.JRLoader;

public class ReportHelperService {

    public static void mostrarReporte(Connection conexion, String nombre, String rutaReporte, HashMap<String, Object> parametros) {
        try {
            JasperReport reporte = (JasperReport) JRLoader.loadObjectFromFile(rutaReporte);
            JasperPrint print = JasperFillManager.fillReport(reporte, parametros, conexion);
            String archivo=nombre+"_"+LocalDate.now().format(DateTimeFormatter.ISO_LOCAL_DATE).toString()+".pdf";
            JasperExportManager.exportReportToPdfFile(print,archivo);
            File pdfFile = new File(archivo);
            if (Desktop.isDesktopSupported() && pdfFile.exists()) {
            Desktop.getDesktop().open(pdfFile);
} else {
    System.out.println("No se puede abrir el PDF automáticamente");
}

        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }
}
