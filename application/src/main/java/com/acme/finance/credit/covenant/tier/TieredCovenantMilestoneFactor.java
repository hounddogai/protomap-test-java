package com.acme.finance.credit.covenant.tier;

/** One step of the tiered covenant milestone calculation. */
public interface TieredCovenantMilestoneFactor {
    String describe();

    double adjust(TieredCovenantMilestone item, double value);
}
