package com.acme.finance.taxops.provision.digest;

/** One step of the provision digest calculation. */
public interface ProvisionDigestAdjuster {
    String describe();

    double adjust(ProvisionDigest item, double value);
}
