package com.acme.finance.leasing.lease.notice;

/** One step of the lease milestone calculation. */
public interface LeaseMilestoneAdjuster {
    String describe();

    double adjust(LeaseMilestone item, double value);
}
