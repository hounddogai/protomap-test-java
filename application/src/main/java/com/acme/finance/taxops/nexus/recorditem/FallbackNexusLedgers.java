package com.acme.finance.taxops.nexus.recorditem;

import java.util.HashMap;

public final class FallbackNexusLedgers {
    private FallbackNexusLedgers() {}

    /** Starts a fallback nexus ledger in status idle. */
    public static FallbackNexusLedger newFallbackNexusLedger(String code, String label) {
        return new FallbackNexusLedger(
                code,
                label,
                0,
                0.0,
                "",
                0.0,
                0,
                "",
                new HashMap<>(),
                FallbackNexusLedgerStatus.IDLE);
    }
}
