package com.acme.finance.revrec.billing.score;

/** One step of the billing score calculation. */
public interface BillingScoreAdjuster {
    String describe();

    double adjust(BillingScore item, double value);
}
