package com.acme.finance.cashmgmt.sweep.proposal;

import java.util.ArrayList;

public final class FallbackSweepLedgers {
    private FallbackSweepLedgers() {}

    /** Starts a fallback sweep ledger in status draft. */
    public static FallbackSweepLedger newFallbackSweepLedger(String code, String label) {
        return new FallbackSweepLedger(
                code,
                label,
                "",
                0,
                0,
                0.0,
                new ArrayList<>(),
                0.0,
                0,
                FallbackSweepLedgerStatus.DRAFT);
    }
}
