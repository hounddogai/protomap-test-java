package com.acme.finance.leasing.renewal.policy;

/** One step of the rolling renewal milestone calculation. */
public interface RollingRenewalMilestoneModifier {
    String describe();

    double adjust(RollingRenewalMilestone item, double value);
}
