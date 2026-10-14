package com.acme.finance.closeops.elimination.cycle;

/** One step of the elimination cycle calculation. */
public interface EliminationCycleFactor {
    String describe();

    double adjust(EliminationCycle item, double value);
}
