package com.acme.finance.closeops.accrual.assignment;

/** One step of the rolling accrual claim calculation. */
public interface RollingAccrualClaimModifier {
    String describe();

    double adjust(RollingAccrualClaim item, double value);
}
