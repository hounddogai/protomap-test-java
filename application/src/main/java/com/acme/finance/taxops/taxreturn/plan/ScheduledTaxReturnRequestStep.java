package com.acme.finance.taxops.taxreturn.plan;

/** One step of the scheduled tax return request calculation. */
public interface ScheduledTaxReturnRequestStep {
    String describe();

    double adjust(ScheduledTaxReturnRequest item, double value);
}
