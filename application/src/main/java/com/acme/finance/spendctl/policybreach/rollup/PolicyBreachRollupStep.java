package com.acme.finance.spendctl.policybreach.rollup;

/** One step of the policy breach rollup calculation. */
public interface PolicyBreachRollupStep {
    String describe();

    double adjust(PolicyBreachRollup item, double value);
}
