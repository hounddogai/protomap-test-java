package com.acme.finance.fpna.allocation.manifest;

public final class TieredAllocationManifests {
    private TieredAllocationManifests() {}

    /** Starts a tiered allocation manifest in status new. */
    public static TieredAllocationManifest newTieredAllocationManifest(String code, String label) {
        return new TieredAllocationManifest(code, label, 0, 0, "", TieredAllocationManifestStatus.NEW);
    }
}
