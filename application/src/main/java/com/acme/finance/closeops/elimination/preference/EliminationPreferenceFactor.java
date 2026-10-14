package com.acme.finance.closeops.elimination.preference;

/** One step of the elimination preference calculation. */
public interface EliminationPreferenceFactor {
    String describe();

    double adjust(EliminationPreference item, double value);
}
