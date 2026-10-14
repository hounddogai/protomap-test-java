package com.acme.finance.fpna.driver.snapshot;

public final class PendingDriverManifests {
    private PendingDriverManifests() {}

    /** Starts a pending driver manifest in status created. */
    public static PendingDriverManifest newPendingDriverManifest(String code, String name) {
        return new PendingDriverManifest(
                code,
                name,
                0,
                "",
                "",
                "",
                "",
                0.0,
                0.0,
                "",
                0,
                PendingDriverManifestStatus.CREATED);
    }
}
