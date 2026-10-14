package com.acme.finance.taxops.nexus.threshold;

public final class TieredNexusProfiles {
    private TieredNexusProfiles() {}

    /** Starts a tiered nexus profile in status idle. */
    public static TieredNexusProfile newTieredNexusProfile(String code, String label) {
        return new TieredNexusProfile(
                code,
                label,
                0.0,
                false,
                "",
                0,
                "",
                "",
                0,
                0,
                false,
                TieredNexusProfileStatus.IDLE);
    }
}
