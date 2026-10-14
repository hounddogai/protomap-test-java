package com.acme.finance.closeops.consolidation.target;

public final class ConsolidationSnapshots {
    private ConsolidationSnapshots() {}

    /** Starts a consolidation snapshot in status created. */
    public static ConsolidationSnapshot newConsolidationSnapshot(String code, String label) {
        return new ConsolidationSnapshot(
                code,
                label,
                0.0,
                "",
                "",
                0.0,
                0,
                0,
                0,
                0,
                ConsolidationSnapshotStatus.CREATED);
    }
}
