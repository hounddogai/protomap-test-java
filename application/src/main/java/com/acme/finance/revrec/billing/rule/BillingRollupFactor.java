package com.acme.finance.revrec.billing.rule;

/** One step of the billing rollup calculation. */
public interface BillingRollupFactor {
    String describe();

    double adjust(BillingRollup item, double value);
}
