package com.acme.finance.spendctl.policybreach.ledger;

/** One step of the policy breach adjustment calculation. */
public interface PolicyBreachAdjustmentModifier {
    String describe();

    double adjust(PolicyBreachAdjustment item, double value);
}
