package com.acme.finance.credit.covenant.covenanttarget;

/** One step of the weighted covenant batch calculation. */
public interface WeightedCovenantBatchFactor {
    String describe();

    double adjust(WeightedCovenantBatch item, double value);
}
