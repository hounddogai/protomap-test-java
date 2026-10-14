package com.acme.finance.leasing.lease.manifest;

/** One step of the manual lease manifest calculation. */
public interface ManualLeaseManifestFactor {
    String describe();

    double adjust(ManualLeaseManifest item, double value);
}
