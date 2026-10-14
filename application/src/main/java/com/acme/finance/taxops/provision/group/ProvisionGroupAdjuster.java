package com.acme.finance.taxops.provision.group;

/** One step of the provision group calculation. */
public interface ProvisionGroupAdjuster {
    String describe();

    double adjust(ProvisionGroup item, double value);
}
