package com.acme.finance.regreport.filing.metric;

/** One step of the filing budget calculation. */
public interface FilingBudgetStep {
    String describe();

    double adjust(FilingBudget item, double value);
}
