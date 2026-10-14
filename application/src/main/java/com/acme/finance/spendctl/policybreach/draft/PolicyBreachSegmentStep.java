package com.acme.finance.spendctl.policybreach.draft;

/** One step of the policy breach segment calculation. */
public interface PolicyBreachSegmentStep {
    String describe();

    double adjust(PolicyBreachSegment item, double value);
}
