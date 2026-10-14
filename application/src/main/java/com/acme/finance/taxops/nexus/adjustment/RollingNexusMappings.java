package com.acme.finance.taxops.nexus.adjustment;

public final class RollingNexusMappings {
    private RollingNexusMappings() {}

    /** Starts a rolling nexus mapping in status created. */
    public static RollingNexusMapping newRollingNexusMapping(String code, String label) {
        return new RollingNexusMapping(code, label, "", 0, "", "", "", 0, RollingNexusMappingStatus.CREATED);
    }
}
