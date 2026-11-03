package fr.pgah;

import java.awt.*;

public class Yeti extends Bestiole {

  private static final String APPARENCES = "YETI";
  private static final int MOUVEMENTS_PAR_APPARENCE = 6;

  private int mouvements;

  public Yeti() {
    mouvements = 0;
  }

  @Override
  public Action getAction(BestioleInfo info) {
    mouvements++;

    if (info.getEnFace() == Voisin.AUTRE) {
      return Action.INFECTER;
    } else if (info.getEnFace() == Voisin.RIEN) {
      return Action.SAUTER;
    } else {
      return Action.DROITE;
    }
  }

  @Override
  public Color getCouleur() {
    return Color.GRAY;
  }

  @Override
  public String toString() {
    int index = (mouvements / MOUVEMENTS_PAR_APPARENCE) % APPARENCES.length();
    return String.valueOf(APPARENCES.charAt(index));
  }
}
