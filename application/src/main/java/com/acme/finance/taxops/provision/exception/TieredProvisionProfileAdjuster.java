package com.acme.finance.taxops.provision.exception;

/** One step of the tiered provision profile calculation. */
public interface TieredProvisionProfileAdjuster {
    String describe();

    double adjust(TieredProvisionProfile item, double value);
}
