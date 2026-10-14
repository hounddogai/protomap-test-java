package com.acme.finance.spendctl.policybreach.metric;

/** One step of the policy breach group calculation. */
public interface PolicyBreachGroupStep {
    String describe();

    double adjust(PolicyBreachGroup item, double value);
}
