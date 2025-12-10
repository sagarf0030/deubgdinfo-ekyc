package com.example.filter;

import java.io.IOException;

import javax.servlet.Filter;
import javax.servlet.FilterChain;
import javax.servlet.FilterConfig;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpServletResponseWrapper;

import org.springframework.core.Ordered;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;


@Component
@Order(Ordered.HIGHEST_PRECEDENCE)
public class CorsFilter implements Filter{

	@Override
	public void doFilter(ServletRequest req, ServletResponse res, FilterChain chain)
			throws IOException, ServletException {
		// TODO Auto-generated method stub
		System.out.println("Filter***********************************");
		 HttpServletResponseWrapper response = (HttpServletResponseWrapper) res;
	        HttpServletRequest request = (HttpServletRequest) req;
	        response.setHeader("Access-Control-Allow-Origin", "http://localhost:4200");//
	        response.setHeader("Access-Control-Allow-Methods", "*");//"POST,GET,OPTION,DELETE,PUT"
	        response.setHeader("Access-Control-Max-Age", "3600");
	        response.setHeader("Access-Control-Allow-Headers", "*");//"Content-Type,Accept,X-Requested-With,remember-me,useremail,uuid,timeperiod,sup[id,supplierUserEmail,supplierId,lastUser,commodityManagerList,email,loginEmail,tenantId,userId,widget,entityType,rfqScope,username,rfqId,quarter,roleId"
	        //response.setHeader("Access-Control-Expose-Headers","yourCustomHeaderIfExist");

	        if ("OPTIONS".equalsIgnoreCase(request.getMethod())) {
	            response.setStatus(HttpServletResponse.SC_OK);
	        } else {
	            chain.doFilter(req, res);
	        }
	}
	
	@Override
    public void init(FilterConfig filterConfig) {
    }

    @Override
    public void destroy() {
    }

}
