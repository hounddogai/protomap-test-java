package com.acme.finance.leasing.renewal.exception;

/** One step of the batched renewal rule calculation. */
public interface BatchedRenewalRuleModifier {
    String describe();

    double adjust(BatchedRenewalRule item, double value);
}
