package com.acme.finance.closeops.accrual.claim;

/** One step of the accrual score calculation. */
public interface AccrualScoreFactor {
    String describe();

    double adjust(AccrualScore item, double value);
}
