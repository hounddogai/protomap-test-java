package com.acme.finance.cashmgmt.pool.manifest;

public final class LegacyPoolManifests {
    private LegacyPoolManifests() {}

    /** Starts a legacy pool manifest in status proposed. */
    public static LegacyPoolManifest newLegacyPoolManifest(String code, String label) {
        return new LegacyPoolManifest(code, label, "", 0, "", "", 0, 0, "", LegacyPoolManifestStatus.PROPOSED);
    }
}
