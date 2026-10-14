package com.acme.finance.spendctl.spendlimit.profile;

public final class SpendLimitRequests {
    private SpendLimitRequests() {}

    /** Starts a spend limit request in status proposed. */
    public static SpendLimitRequest newSpendLimitRequest(String code, String title) {
        return new SpendLimitRequest(code, title, 0.0, 0, "", SpendLimitRequestStatus.PROPOSED);
    }
}
