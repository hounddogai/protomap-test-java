package com.acme.finance.closeops.accrual.notice;

/** One step of the accrual window calculation. */
public interface AccrualWindowStep {
    String describe();

    double adjust(AccrualWindow item, double value);
}
