package com.poly.servlet;

import java.io.IOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet({"/crud/create","/crud/update","/crud/delete","/crud/edit/2024"})

public class CrudServlet extends HttpServlet {
	protected void service(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        String uri = req.getServletPath();

        if (uri.contains("create")) {
        	this.create(req, resp);
        } 
        else if (uri.contains("update")) {
        	this.update(req, resp);
        }
        else if (uri.contains("delete")) {
        	this.delete(req, resp);
        }
        else if (uri.contains("edit")) {
        	this.edit(req, resp);
        }
        req.getRequestDispatcher("/views/crud/create.jsp").forward(req, resp);
    }

	private void edit(HttpServletRequest req, HttpServletResponse resp) {
		// TODO Auto-generated method stub
		
	}

	private void delete(HttpServletRequest req, HttpServletResponse resp) {
		// TODO Auto-generated method stub
		
	}

	private void update(HttpServletRequest req, HttpServletResponse resp) {
		// TODO Auto-generated method stub
		
	}

	private void create(HttpServletRequest req, HttpServletResponse resp) {
		// TODO Auto-generated method stub
		
	}
}

