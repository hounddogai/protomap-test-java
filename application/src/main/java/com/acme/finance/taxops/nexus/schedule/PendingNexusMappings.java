package com.acme.finance.taxops.nexus.schedule;

public final class PendingNexusMappings {
    private PendingNexusMappings() {}

    /** Starts a pending nexus mapping in status idle. */
    public static PendingNexusMapping newPendingNexusMapping(String code, String label) {
        return new PendingNexusMapping(
                code,
                label,
                0.0,
                0.0,
                "",
                0.0,
                "",
                "",
                0.0,
                0.0,
                0.0,
                PendingNexusMappingStatus.IDLE);
    }
}
