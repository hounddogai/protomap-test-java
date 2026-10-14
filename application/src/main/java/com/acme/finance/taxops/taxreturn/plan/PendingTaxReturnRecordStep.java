package com.acme.finance.taxops.taxreturn.plan;

/** One step of the pending tax return record calculation. */
public interface PendingTaxReturnRecordStep {
    String describe();

    double adjust(PendingTaxReturnRecord item, double value);
}
