package com.acme.finance.taxops.provision.provisionprofile;

/** One step of the pending provision profile calculation. */
public interface PendingProvisionProfileAdjuster {
    String describe();

    double adjust(PendingProvisionProfile item, double value);
}
