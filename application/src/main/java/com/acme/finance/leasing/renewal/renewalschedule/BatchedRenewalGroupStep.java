package com.acme.finance.leasing.renewal.renewalschedule;

/** One step of the batched renewal group calculation. */
public interface BatchedRenewalGroupStep {
    String describe();

    double adjust(BatchedRenewalGroup item, double value);
}
