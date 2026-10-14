package com.acme.finance.investor.capitalcall.policy;

public final class CapitalCallRollups {
    private CapitalCallRollups() {}

    /** Starts a capital call rollup in status proposed. */
    public static CapitalCallRollup newCapitalCallRollup(String code, String name) {
        return new CapitalCallRollup(code, name, 0, 0.0, 0, 0, "", 0, CapitalCallRollupStatus.PROPOSED);
    }
}
