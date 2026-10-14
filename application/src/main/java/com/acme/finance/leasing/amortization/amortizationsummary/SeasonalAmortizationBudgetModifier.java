package com.acme.finance.leasing.amortization.amortizationsummary;

/** One step of the seasonal amortization budget calculation. */
public interface SeasonalAmortizationBudgetModifier {
    String describe();

    double adjust(SeasonalAmortizationBudget item, double value);
}
