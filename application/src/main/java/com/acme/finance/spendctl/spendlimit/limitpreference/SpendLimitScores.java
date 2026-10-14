package com.acme.finance.spendctl.spendlimit.limitpreference;

public final class SpendLimitScores {
    private SpendLimitScores() {}

    /** Starts a spend limit score in status idle. */
    public static SpendLimitScore newSpendLimitScore(String code, String name) {
        return new SpendLimitScore(code, name, 0.0, 0, 0.0, SpendLimitScoreStatus.IDLE);
    }
}
