package com.acme.finance.leasing.renewal.renewalproposal;

/** One step of the scheduled renewal rollup calculation. */
public interface ScheduledRenewalRollupStep {
    String describe();

    double adjust(ScheduledRenewalRollup item, double value);
}
