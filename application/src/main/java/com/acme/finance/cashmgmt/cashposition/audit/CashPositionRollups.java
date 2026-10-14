package com.acme.finance.cashmgmt.cashposition.audit;

public final class CashPositionRollups {
    private CashPositionRollups() {}

    /** Starts a cash position rollup in status created. */
    public static CashPositionRollup newCashPositionRollup(String code, String name) {
        return new CashPositionRollup(code, name, "", 0, "", CashPositionRollupStatus.CREATED);
    }
}
