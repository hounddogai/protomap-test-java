package com.acme.finance.spendctl.policybreach.breachwindow;

/** One step of the legacy policy breach summary calculation. */
public interface LegacyPolicyBreachSummaryFactor {
    String describe();

    double adjust(LegacyPolicyBreachSummary item, double value);
}
