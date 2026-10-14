package com.acme.finance.closeops.accrual.notice;

/** One step of the accrual adjustment calculation. */
public interface AccrualAdjustmentModifier {
    String describe();

    double adjust(AccrualAdjustment item, double value);
}
