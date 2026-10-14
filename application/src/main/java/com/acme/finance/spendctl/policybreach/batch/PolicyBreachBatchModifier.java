package com.acme.finance.spendctl.policybreach.batch;

/** One step of the policy breach batch calculation. */
public interface PolicyBreachBatchModifier {
    String describe();

    double adjust(PolicyBreachBatch item, double value);
}
