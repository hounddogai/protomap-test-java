package com.acme.finance.credit.covenant.notice;

/** One step of the covenant batch calculation. */
public interface CovenantBatchFactor {
    String describe();

    double adjust(CovenantBatch item, double value);
}
