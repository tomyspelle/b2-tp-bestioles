package fr.pgah;

import java.awt.*;

public class TigreBlanc extends Tigre {

  private boolean aInfecte;

  public TigreBlanc() {
    aInfecte = false;
  }

  @Override
  public Action getAction(BestioleInfo info) {
    Action action = super.getAction(info);

    if (action == Action.INFECTER) {
      aInfecte = true;
    }

    return action;
  }

  @Override
  public Color getCouleur() {
    return Color.WHITE;
  }

  @Override
  public String toString() {
    return aInfecte ? "B" : "b";
  }
}
