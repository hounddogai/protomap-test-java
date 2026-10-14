package com.acme.finance.taxops.provision.provisionprofile;

/** One step of the provision adjustment calculation. */
public interface ProvisionAdjustmentStep {
    String describe();

    double adjust(ProvisionAdjustment item, double value);
}
