package com.acme.finance.taxops.provision.summary;

/** One step of the provision estimate calculation. */
public interface ProvisionEstimateFactor {
    String describe();

    double adjust(ProvisionEstimate item, double value);
}
