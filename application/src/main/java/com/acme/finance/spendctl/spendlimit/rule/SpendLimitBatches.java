package com.acme.finance.spendctl.spendlimit.rule;

public final class SpendLimitBatches {
    private SpendLimitBatches() {}

    /** Starts a spend limit batch in status open. */
    public static SpendLimitBatch newSpendLimitBatch(String code, String title) {
        return new SpendLimitBatch(code, title, "", 0.0, 0.0, 0, 0, "", SpendLimitBatchStatus.OPEN);
    }
}
