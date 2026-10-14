package com.acme.finance.taxops.nexus.score;

public final class PendingNexusEntries {
    private PendingNexusEntries() {}

    /** Starts a pending nexus entry in status open. */
    public static PendingNexusEntry newPendingNexusEntry(String code, String title) {
        return new PendingNexusEntry(
                code,
                title,
                "",
                "",
                0,
                "",
                false,
                0.0,
                0.0,
                0.0,
                0.0,
                PendingNexusEntryStatus.OPEN);
    }
}
