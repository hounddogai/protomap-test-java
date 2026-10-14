package com.acme.finance.revrec.billing.budget;

/** One step of the billing budget calculation. */
public interface BillingBudgetStep {
    String describe();

    double adjust(BillingBudget item, double value);
}
