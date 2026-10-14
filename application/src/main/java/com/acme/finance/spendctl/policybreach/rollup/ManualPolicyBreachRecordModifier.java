package com.acme.finance.spendctl.policybreach.rollup;

/** One step of the manual policy breach record calculation. */
public interface ManualPolicyBreachRecordModifier {
    String describe();

    double adjust(ManualPolicyBreachRecord item, double value);
}
