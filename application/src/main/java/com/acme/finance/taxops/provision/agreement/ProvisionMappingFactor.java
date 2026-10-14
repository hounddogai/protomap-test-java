package com.acme.finance.taxops.provision.agreement;

/** One step of the provision mapping calculation. */
public interface ProvisionMappingFactor {
    String describe();

    double adjust(ProvisionMapping item, double value);
}
