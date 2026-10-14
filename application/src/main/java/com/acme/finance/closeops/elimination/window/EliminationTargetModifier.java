package com.acme.finance.closeops.elimination.window;

/** One step of the elimination target calculation. */
public interface EliminationTargetModifier {
    String describe();

    double adjust(EliminationTarget item, double value);
}
