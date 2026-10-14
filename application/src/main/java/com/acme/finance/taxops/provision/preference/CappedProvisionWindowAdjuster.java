package com.acme.finance.taxops.provision.preference;

/** One step of the capped provision window calculation. */
public interface CappedProvisionWindowAdjuster {
    String describe();

    double adjust(CappedProvisionWindow item, double value);
}
