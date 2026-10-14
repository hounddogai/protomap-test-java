package com.acme.finance.taxops.nexus.budget;

public final class PendingNexusManifests {
    private PendingNexusManifests() {}

    /** Starts a pending nexus manifest in status planned. */
    public static PendingNexusManifest newPendingNexusManifest(String code, String title) {
        return new PendingNexusManifest(code, title, 0, 0, 0, 0, 0, 0, "", "", 0.0, PendingNexusManifestStatus.PLANNED);
    }
}
