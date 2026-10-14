package com.acme.finance.cashmgmt.pool.allocation;

import java.util.ArrayList;

public final class StrictPoolLedgers {
    private StrictPoolLedgers() {}

    /** Starts a strict pool ledger in status created. */
    public static StrictPoolLedger newStrictPoolLedger(String code, String name) {
        return new StrictPoolLedger(code, name, "", "", "", new ArrayList<>(), "", 0, StrictPoolLedgerStatus.CREATED);
    }
}
