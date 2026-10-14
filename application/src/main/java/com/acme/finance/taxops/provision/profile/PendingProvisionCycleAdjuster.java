package com.acme.finance.taxops.provision.profile;

/** One step of the pending provision cycle calculation. */
public interface PendingProvisionCycleAdjuster {
    String describe();

    double adjust(PendingProvisionCycle item, double value);
}
