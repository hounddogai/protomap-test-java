package com.acme.finance.spendctl.policybreach.metric;

/** One step of the policy breach summary calculation. */
public interface PolicyBreachSummaryFactor {
    String describe();

    double adjust(PolicyBreachSummary item, double value);
}
