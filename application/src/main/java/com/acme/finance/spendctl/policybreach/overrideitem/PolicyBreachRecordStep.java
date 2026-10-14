package com.acme.finance.spendctl.policybreach.overrideitem;

/** One step of the policy breach record calculation. */
public interface PolicyBreachRecordStep {
    String describe();

    double adjust(PolicyBreachRecord item, double value);
}
