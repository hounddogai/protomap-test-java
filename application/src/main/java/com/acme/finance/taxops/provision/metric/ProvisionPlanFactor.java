package com.acme.finance.taxops.provision.metric;

/** One step of the provision plan calculation. */
public interface ProvisionPlanFactor {
    String describe();

    double adjust(ProvisionPlan item, double value);
}
