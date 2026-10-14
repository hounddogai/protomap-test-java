package com.acme.finance.leasing.lease.exception;

/** One step of the primary lease manifest calculation. */
public interface PrimaryLeaseManifestStep {
    String describe();

    double adjust(PrimaryLeaseManifest item, double value);
}
