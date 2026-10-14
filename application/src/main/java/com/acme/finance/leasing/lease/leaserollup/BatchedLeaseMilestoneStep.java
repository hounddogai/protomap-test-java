package com.acme.finance.leasing.lease.leaserollup;

/** One step of the batched lease milestone calculation. */
public interface BatchedLeaseMilestoneStep {
    String describe();

    double adjust(BatchedLeaseMilestone item, double value);
}
