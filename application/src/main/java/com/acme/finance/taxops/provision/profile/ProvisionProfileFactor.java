package com.acme.finance.taxops.provision.profile;

/** One step of the provision profile calculation. */
public interface ProvisionProfileFactor {
    String describe();

    double adjust(ProvisionProfile item, double value);
}
