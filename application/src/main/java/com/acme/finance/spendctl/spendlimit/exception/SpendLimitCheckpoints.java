package com.acme.finance.spendctl.spendlimit.exception;

public final class SpendLimitCheckpoints {
    private SpendLimitCheckpoints() {}

    /** Starts a spend limit checkpoint in status proposed. */
    public static SpendLimitCheckpoint newSpendLimitCheckpoint(String code, String title) {
        return new SpendLimitCheckpoint(code, title, "", 0.0, "", SpendLimitCheckpointStatus.PROPOSED);
    }
}
