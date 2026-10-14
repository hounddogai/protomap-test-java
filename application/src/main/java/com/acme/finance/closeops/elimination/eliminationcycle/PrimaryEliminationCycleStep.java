package com.acme.finance.closeops.elimination.eliminationcycle;

/** One step of the primary elimination cycle calculation. */
public interface PrimaryEliminationCycleStep {
    String describe();

    double adjust(PrimaryEliminationCycle item, double value);
}
