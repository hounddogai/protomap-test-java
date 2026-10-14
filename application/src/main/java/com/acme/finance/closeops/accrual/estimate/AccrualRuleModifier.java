package com.acme.finance.closeops.accrual.estimate;

/** One step of the accrual rule calculation. */
public interface AccrualRuleModifier {
    String describe();

    double adjust(AccrualRule item, double value);
}
