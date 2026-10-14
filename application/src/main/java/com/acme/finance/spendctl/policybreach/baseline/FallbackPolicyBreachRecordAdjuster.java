package com.acme.finance.spendctl.policybreach.baseline;

/** One step of the fallback policy breach record calculation. */
public interface FallbackPolicyBreachRecordAdjuster {
    String describe();

    double adjust(FallbackPolicyBreachRecord item, double value);
}
