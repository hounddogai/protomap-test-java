package com.acme.finance.cashmgmt.pool.score;

import java.util.HashMap;

public final class RegionalPoolLedgers {
    private RegionalPoolLedgers() {}

    /** Starts a regional pool ledger in status created. */
    public static RegionalPoolLedger newRegionalPoolLedger(String code, String title) {
        return new RegionalPoolLedger(code, title, new HashMap<>(), 0.0, "", 0, 0.0, RegionalPoolLedgerStatus.CREATED);
    }
}
