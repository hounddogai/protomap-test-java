package com.acme.finance.taxops.nexus.proposal;

public final class NexusEntries {
    private NexusEntries() {}

    /** Starts a nexus entry in status created. */
    public static NexusEntry newNexusEntry(String code, String label) {
        return new NexusEntry(code, label, 0.0, 0.0, "", "", 0.0, NexusEntryStatus.CREATED);
    }
}
