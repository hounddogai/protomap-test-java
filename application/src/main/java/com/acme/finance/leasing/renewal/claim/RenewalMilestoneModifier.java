package com.acme.finance.leasing.renewal.claim;

/** One step of the renewal milestone calculation. */
public interface RenewalMilestoneModifier {
    String describe();

    double adjust(RenewalMilestone item, double value);
}
