package com.acme.finance.leasing.lease.leaseplan;

/** One step of the regional lease plan calculation. */
public interface RegionalLeasePlanStep {
    String describe();

    double adjust(RegionalLeasePlan item, double value);
}
