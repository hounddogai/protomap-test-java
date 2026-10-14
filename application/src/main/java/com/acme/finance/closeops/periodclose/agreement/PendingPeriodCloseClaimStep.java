package com.acme.finance.closeops.periodclose.agreement;

/** One step of the pending period close claim calculation. */
public interface PendingPeriodCloseClaimStep {
    String describe();

    double adjust(PendingPeriodCloseClaim item, double value);
}
