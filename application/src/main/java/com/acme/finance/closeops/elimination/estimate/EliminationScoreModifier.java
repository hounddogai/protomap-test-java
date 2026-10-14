package com.acme.finance.closeops.elimination.estimate;

/** One step of the elimination score calculation. */
public interface EliminationScoreModifier {
    String describe();

    double adjust(EliminationScore item, double value);
}
