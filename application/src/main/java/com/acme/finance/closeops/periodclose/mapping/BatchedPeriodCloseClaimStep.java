package com.acme.finance.closeops.periodclose.mapping;

/** One step of the batched period close claim calculation. */
public interface BatchedPeriodCloseClaimStep {
    String describe();

    double adjust(BatchedPeriodCloseClaim item, double value);
}
