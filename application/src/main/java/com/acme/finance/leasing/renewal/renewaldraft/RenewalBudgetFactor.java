package com.acme.finance.leasing.renewal.renewaldraft;

/** One step of the renewal budget calculation. */
public interface RenewalBudgetFactor {
    String describe();

    double adjust(RenewalBudget item, double value);
}
