/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package zw.co.rbz.feximets.views;

import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.component.html.H1;
import com.vaadin.flow.component.html.Image;
import com.vaadin.flow.component.login.LoginForm;
import com.vaadin.flow.component.login.LoginI18n;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.router.Route;

/**
 *
 * @author : Chatwel Ncube
 * Date    : 23 Apr 26
 * Version : 1
 */
@Route("login")
public class LoginView extends VerticalLayout {
    public LoginView() {
        // RBZ Logo
        Image logo = new Image("themes/rbz/logo.png", "Reserve Bank of Zimbabwe Logo");
        logo.addClassName("rbz-logo");

        // Title
        H1 title = new H1("Reserve Bank of Zimbabwe");

        // Login form
        LoginForm loginForm = new LoginForm();
        loginForm.setForgotPasswordButtonVisible(true); // hides the link

        // Customize labels/messages
        LoginI18n i18n = LoginI18n.createDefault();
        i18n.getForm().setTitle("Systems Intergration Management");
        i18n.getForm().setUsername("Username");
        i18n.getForm().setPassword("Password");
        i18n.getForm().setSubmit("Sign in");
        loginForm.setI18n(i18n);

        // Handle login event
        loginForm.addLoginListener(e -> {
            String username = e.getUsername();
            String password = e.getPassword();
            // TODO: Implement RBZ authentication logic
        });
        
        // Footer
        Div footer = new Div();
        footer.setText("© 2026 Reserve Bank of Zimbabwe - All rights reserved");
        footer.addClassName("footer"); // assign CSS class

        // Layout styling
        getStyle().set("background-color", "white");
        setAlignItems(Alignment.CENTER);
        setSizeFull();

        add(logo, title, loginForm, footer);
    }
}
