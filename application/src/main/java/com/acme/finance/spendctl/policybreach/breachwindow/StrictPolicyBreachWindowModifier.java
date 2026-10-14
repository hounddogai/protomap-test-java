package com.acme.finance.spendctl.policybreach.breachwindow;

/** One step of the strict policy breach window calculation. */
public interface StrictPolicyBreachWindowModifier {
    String describe();

    double adjust(StrictPolicyBreachWindow item, double value);
}
