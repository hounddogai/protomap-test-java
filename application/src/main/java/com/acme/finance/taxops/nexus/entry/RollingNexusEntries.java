package com.acme.finance.taxops.nexus.entry;

public final class RollingNexusEntries {
    private RollingNexusEntries() {}

    /** Starts a rolling nexus entry in status draft. */
    public static RollingNexusEntry newRollingNexusEntry(String code, String label) {
        return new RollingNexusEntry(code, label, 0.0, "", 0.0, "", 0.0, 0, RollingNexusEntryStatus.DRAFT);
    }
}
