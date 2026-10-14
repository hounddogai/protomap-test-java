package com.acme.finance.leasing.amortization.amortizationrule;

/** One step of the legacy amortization budget calculation. */
public interface LegacyAmortizationBudgetFactor {
    String describe();

    double adjust(LegacyAmortizationBudget item, double value);
}
