package com.acme.finance.investor.nav.batch;

public final class NavLedgers {
    private NavLedgers() {}

    /** Starts a nav ledger in status created. */
    public static NavLedger newNavLedger(String code, String name) {
        return new NavLedger(code, name, "", "", 0, NavLedgerStatus.CREATED);
    }
}
