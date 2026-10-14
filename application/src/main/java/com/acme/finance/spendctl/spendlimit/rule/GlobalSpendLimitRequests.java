package com.acme.finance.spendctl.spendlimit.rule;

public final class GlobalSpendLimitRequests {
    private GlobalSpendLimitRequests() {}

    /** Starts a global spend limit request in status idle. */
    public static GlobalSpendLimitRequest newGlobalSpendLimitRequest(String code, String name) {
        return new GlobalSpendLimitRequest(code, name, "", 0, 0.0, "", 0, GlobalSpendLimitRequestStatus.IDLE);
    }
}
