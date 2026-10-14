package com.acme.finance.cashmgmt.pool.ledger;

public final class FallbackPoolLedgers {
    private FallbackPoolLedgers() {}

    /** Starts a fallback pool ledger in status proposed. */
    public static FallbackPoolLedger newFallbackPoolLedger(String code, String name) {
        return new FallbackPoolLedger(
                code,
                name,
                0.0,
                0,
                "",
                0.0,
                "",
                "",
                false,
                "",
                FallbackPoolLedgerStatus.PROPOSED);
    }
}
