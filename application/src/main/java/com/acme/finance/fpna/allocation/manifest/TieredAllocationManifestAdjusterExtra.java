package com.acme.finance.fpna.allocation.manifest;

/** One step of the tiered allocation manifest calculation. */
public interface TieredAllocationManifestAdjusterExtra {
    String describe();

    double adjust(TieredAllocationManifest item, double value);
}
