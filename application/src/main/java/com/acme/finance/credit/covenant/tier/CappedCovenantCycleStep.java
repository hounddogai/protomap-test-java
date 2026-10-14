package com.acme.finance.credit.covenant.tier;

/** One step of the capped covenant cycle calculation. */
public interface CappedCovenantCycleStep {
    String describe();

    double adjust(CappedCovenantCycle item, double value);
}
