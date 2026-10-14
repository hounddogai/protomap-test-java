package com.acme.finance.fpna.allocation.bundle;

import java.util.ArrayList;

public final class StrictAllocationManifests {
    private StrictAllocationManifests() {}

    /** Starts a strict allocation manifest in status planned. */
    public static StrictAllocationManifest newStrictAllocationManifest(String code, String label) {
        return new StrictAllocationManifest(
                code,
                label,
                0.0,
                "",
                0.0,
                0,
                0,
                "",
                0,
                new ArrayList<>(),
                0.0,
                StrictAllocationManifestStatus.PLANNED);
    }
}
