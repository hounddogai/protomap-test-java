package com.acme.finance.closeops.accrual.slot;

/** One step of the tiered accrual claim calculation. */
public interface TieredAccrualClaimModifier {
    String describe();

    double adjust(TieredAccrualClaim item, double value);
}
