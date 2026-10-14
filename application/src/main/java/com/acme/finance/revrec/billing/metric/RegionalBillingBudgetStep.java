package com.acme.finance.revrec.billing.metric;

/** One step of the regional billing budget calculation. */
public interface RegionalBillingBudgetStep {
    String describe();

    double adjust(RegionalBillingBudget item, double value);
}
