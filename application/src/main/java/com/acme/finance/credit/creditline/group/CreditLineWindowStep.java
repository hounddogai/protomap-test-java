package com.acme.finance.credit.creditline.group;

/** One step of the credit line window calculation. */
public interface CreditLineWindowStep {
    String describe();

    double adjust(CreditLineWindow item, double value);
}
