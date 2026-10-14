package com.acme.finance.closeops.periodclose.budget;

/** One step of the period close budget calculation. */
public interface PeriodCloseBudgetModifier {
    String describe();

    double adjust(PeriodCloseBudget item, double value);
}
