package com.acme.finance.investor.nav.batch;

/** One step of the manual nav budget calculation. */
public interface ManualNavBudgetFactor {
    String describe();

    double adjust(ManualNavBudget item, double value);
}
