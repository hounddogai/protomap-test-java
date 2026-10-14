package com.acme.finance.leasing.lease.milestone;

/** One step of the strict lease milestone calculation. */
public interface StrictLeaseMilestoneModifier {
    String describe();

    double adjust(StrictLeaseMilestone item, double value);
}
