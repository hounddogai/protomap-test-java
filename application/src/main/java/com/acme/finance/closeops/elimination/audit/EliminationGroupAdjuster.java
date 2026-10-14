package com.acme.finance.closeops.elimination.audit;

/** One step of the elimination group calculation. */
public interface EliminationGroupAdjuster {
    String describe();

    double adjust(EliminationGroup item, double value);
}
