package com.acme.finance.regreport.validation.budget;

/** One step of the strict validation budget calculation. */
public interface StrictValidationBudgetAdjuster {
    String describe();

    double adjust(StrictValidationBudget item, double value);
}
