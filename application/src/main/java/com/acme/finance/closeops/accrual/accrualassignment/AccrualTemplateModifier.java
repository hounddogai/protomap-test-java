package com.acme.finance.closeops.accrual.accrualassignment;

/** One step of the accrual template calculation. */
public interface AccrualTemplateModifier {
    String describe();

    double adjust(AccrualTemplate item, double value);
}
