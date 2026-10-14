package com.acme.finance.taxops.nexus.target;

public final class LegacyNexusEntries {
    private LegacyNexusEntries() {}

    /** Starts a legacy nexus entry in status idle. */
    public static LegacyNexusEntry newLegacyNexusEntry(String code, String title) {
        return new LegacyNexusEntry(code, title, 0.0, "", 0.0, "", 0.0, LegacyNexusEntryStatus.IDLE);
    }
}
