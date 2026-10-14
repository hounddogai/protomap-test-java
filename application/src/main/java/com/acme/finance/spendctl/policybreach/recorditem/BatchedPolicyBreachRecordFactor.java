package com.acme.finance.spendctl.policybreach.recorditem;

/** One step of the batched policy breach record calculation. */
public interface BatchedPolicyBreachRecordFactor {
    String describe();

    double adjust(BatchedPolicyBreachRecord item, double value);
}
