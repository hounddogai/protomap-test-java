package com.acme.finance.cashmgmt.pool.template;

import java.util.HashMap;

public final class PoolLedgers {
    private PoolLedgers() {}

    /** Starts a pool ledger in status requested. */
    public static PoolLedger newPoolLedger(String code, String label) {
        return new PoolLedger(code, label, 0, 0, 0.0, 0, "", new HashMap<>(), PoolLedgerStatus.REQUESTED);
    }
}
