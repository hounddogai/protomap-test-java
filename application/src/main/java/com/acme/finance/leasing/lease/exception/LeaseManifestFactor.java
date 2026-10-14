package com.acme.finance.leasing.lease.exception;

/** One step of the lease manifest calculation. */
public interface LeaseManifestFactor {
    String describe();

    double adjust(LeaseManifest item, double value);
}
