package com.acme.finance.spendctl.policybreach.rollup;

/** One step of the policy breach exception calculation. */
public interface PolicyBreachExceptionModifier {
    String describe();

    double adjust(PolicyBreachException item, double value);
}
