package com.acme.finance.closeops.accrual.rule;

/** One step of the weighted accrual snapshot calculation. */
public interface WeightedAccrualSnapshotModifier {
    String describe();

    double adjust(WeightedAccrualSnapshot item, double value);
}
