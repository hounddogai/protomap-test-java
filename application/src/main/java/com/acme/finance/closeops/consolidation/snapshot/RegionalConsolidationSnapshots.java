package com.acme.finance.closeops.consolidation.snapshot;

import java.util.HashMap;

public final class RegionalConsolidationSnapshots {
    private RegionalConsolidationSnapshots() {}

    /** Starts a regional consolidation snapshot in status proposed. */
    public static RegionalConsolidationSnapshot newRegionalConsolidationSnapshot(String code, String name) {
        return new RegionalConsolidationSnapshot(
                code,
                name,
                0.0,
                0.0,
                0.0,
                new HashMap<>(),
                0.0,
                false,
                RegionalConsolidationSnapshotStatus.PROPOSED);
    }
}
