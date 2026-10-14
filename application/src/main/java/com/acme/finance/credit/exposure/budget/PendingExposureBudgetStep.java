package com.acme.finance.credit.exposure.budget;

/** One step of the pending exposure budget calculation. */
public interface PendingExposureBudgetStep {
    String describe();

    double adjust(PendingExposureBudget item, double value);
}
