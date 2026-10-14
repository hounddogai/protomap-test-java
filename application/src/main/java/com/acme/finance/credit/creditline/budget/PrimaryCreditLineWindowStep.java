package com.acme.finance.credit.creditline.budget;

/** One step of the primary credit line window calculation. */
public interface PrimaryCreditLineWindowStep {
    String describe();

    double adjust(PrimaryCreditLineWindow item, double value);
}
