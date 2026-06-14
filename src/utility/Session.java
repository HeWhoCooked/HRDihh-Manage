/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package utility;

/**
 *
 * @author Jaw
 */
public class Session {

    private static String loggedInUsername = null;
    private static String role = null;

    public static void setLoggedInUser(String username) {
        loggedInUsername = username;
    }

    public static String getLoggedInUser() {
        return loggedInUsername;
    }

    public static void clearSession() {
        loggedInUsername = null;
        role = null;
    }

    public static boolean isLoggedIn() {
        return loggedInUsername != null;
    }
}
