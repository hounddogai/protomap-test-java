package com.acme.finance.taxops.nexus.template;

public final class CappedNexusProfiles {
    private CappedNexusProfiles() {}

    /** Starts a capped nexus profile in status idle. */
    public static CappedNexusProfile newCappedNexusProfile(String code, String name) {
        return new CappedNexusProfile(
                code,
                name,
                0,
                "",
                0,
                false,
                "",
                0.0,
                0.0,
                "",
                0.0,
                CappedNexusProfileStatus.IDLE);
    }
}
