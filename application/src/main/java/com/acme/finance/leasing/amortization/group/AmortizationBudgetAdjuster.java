package com.acme.finance.leasing.amortization.group;

/** One step of the amortization budget calculation. */
public interface AmortizationBudgetAdjuster {
    String describe();

    double adjust(AmortizationBudget item, double value);
}
