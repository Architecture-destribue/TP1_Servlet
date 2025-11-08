import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;
import java.io.*;
import java.util.*;
@WebServlet("/InfoServlet")
public class InfoServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        PrintWriter out = response.getWriter();
        String typeMime = request.getContentType(); 
        String protocole = request.getProtocol();
        String adresseIP = request.getRemoteAddr();
        String nomClient = request.getRemoteHost();
        String nomServeur = request.getServerName();
        int portServeur = request.getServerPort();
        String scheme = request.getScheme(); 
        out.println("<!DOCTYPE html>");
        out.println("<html><head><meta charset='UTF-8'><title>Infos Client</title>");
        out.println("</head><body>");
        out.println("<h1>Informations sur la requête</h1>");
        out.println("<ul>");
        out.println("<li>Type mime de la requête : " + typeMime + "</li>");
        out.println("<li>Protocole de la requête : " + protocole + "</li>");
        out.println("<li>Adresse IP du client : " + adresseIP + "</li>");
        out.println("<li>Nom du client : " + nomClient + "</li>");
        out.println("<li>Nom du serveur qui a reçu la requête : " + nomServeur + "</li>");
        out.println("<li>Port du serveur qui a reçu la requête : " + portServeur + "</li>");
        out.println("<li>Scheme : " + scheme + "</li>");
        out.println("</ul>");
        out.println("<h2>Liste des paramètres</h2>");
        for(Enumeration <String> paramsListe=request.getParameterNames();paramsListe.hasMoreElements();) {
        	String param = paramsListe.nextElement();
        	out.println(param+": "+request.getParameter(param)+"<br><br>");
        }
        out.println("</body></html>");
    }
}
