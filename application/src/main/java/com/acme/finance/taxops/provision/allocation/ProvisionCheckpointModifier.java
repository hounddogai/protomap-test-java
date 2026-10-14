package com.acme.finance.taxops.provision.allocation;

/** One step of the provision checkpoint calculation. */
public interface ProvisionCheckpointModifier {
    String describe();

    double adjust(ProvisionCheckpoint item, double value);
}
