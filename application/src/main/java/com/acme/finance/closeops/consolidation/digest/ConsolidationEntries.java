package com.acme.finance.closeops.consolidation.digest;

import java.util.HashMap;

public final class ConsolidationEntries {
    private ConsolidationEntries() {}

    /** Starts a consolidation entry in status idle. */
    public static ConsolidationEntry newConsolidationEntry(String code, String title) {
        return new ConsolidationEntry(
                code,
                title,
                0.0,
                0,
                0.0,
                "",
                "",
                0,
                new HashMap<>(),
                ConsolidationEntryStatus.IDLE);
    }
}
