package com.acme.finance.closeops.periodclose.rule;

/** One step of the period close rule calculation. */
public interface PeriodCloseRuleModifier {
    String describe();

    double adjust(PeriodCloseRule item, double value);
}
