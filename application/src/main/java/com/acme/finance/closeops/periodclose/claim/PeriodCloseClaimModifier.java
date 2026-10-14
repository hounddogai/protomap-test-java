package com.acme.finance.closeops.periodclose.claim;

/** One step of the period close claim calculation. */
public interface PeriodCloseClaimModifier {
    String describe();

    double adjust(PeriodCloseClaim item, double value);
}
