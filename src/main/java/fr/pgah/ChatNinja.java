package fr.pgah;

import java.awt.*;

public class ChatNinja extends Bestiole {

    @Override
    public Action getAction(BestioleInfo info) {
        if (info.getEnFace() == Voisin.AUTRE) {
            return Action.INFECTER;
        } else if (info.getEnFace() == Voisin.RIEN) {
            return Action.SAUTER;
        } else {
            return Action.GAUCHE;
        }
    }

    @Override
    public Color getCouleur() {
        return Color.RED;
    }

    @Override
    public String toString() {
        return "?";
    }
}
