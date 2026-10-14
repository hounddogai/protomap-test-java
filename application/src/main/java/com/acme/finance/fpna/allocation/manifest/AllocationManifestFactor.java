package com.acme.finance.fpna.allocation.manifest;

/** One step of the allocation manifest calculation. */
public interface AllocationManifestFactor {
    String describe();

    double adjust(AllocationManifest item, double value);
}
