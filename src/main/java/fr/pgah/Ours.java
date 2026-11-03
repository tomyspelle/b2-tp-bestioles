package fr.pgah;

import java.awt.*;

public class Ours extends Bestiole {

  private final boolean polaire;
  private boolean slash;

  public Ours(boolean polaire) {
    this.polaire = polaire;
    this.slash = true;
  }

  @Override
  public Action getAction(BestioleInfo info) {
    slash = !slash;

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
    if (polaire) {
      return Color.WHITE;
    } else {
      return Color.BLACK;
    }
  }

  @Override
  public String toString() {
    return slash ? "/" : "\\";
  }
}
