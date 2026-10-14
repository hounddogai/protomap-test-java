package com.acme.finance.closeops.periodclose.agreement;

/** One step of the lenient period close rule calculation. */
public interface LenientPeriodCloseRuleModifier {
    String describe();

    double adjust(LenientPeriodCloseRule item, double value);
}
