package com.acme.finance.spendctl.policybreach.plan;

/** One step of the rolling policy breach segment calculation. */
public interface RollingPolicyBreachSegmentFactor {
    String describe();

    double adjust(RollingPolicyBreachSegment item, double value);
}
