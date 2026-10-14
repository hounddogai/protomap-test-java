package com.acme.finance.fpna.allocation.manifest;

public final class AllocationManifests {
    private AllocationManifests() {}

    /** Starts a allocation manifest in status planned. */
    public static AllocationManifest newAllocationManifest(String code, String name) {
        return new AllocationManifest(code, name, "", 0.0, 0, "", AllocationManifestStatus.PLANNED);
    }
}
