package com.acme.finance.spendctl.spendlimit.limitpreference;

public final class BatchedSpendLimitTargets {
    private BatchedSpendLimitTargets() {}

    /** Starts a batched spend limit target in status planned. */
    public static BatchedSpendLimitTarget newBatchedSpendLimitTarget(String code, String title) {
        return new BatchedSpendLimitTarget(
                code,
                title,
                0.0,
                0.0,
                "",
                "",
                0,
                0.0,
                "",
                BatchedSpendLimitTargetStatus.PLANNED);
    }
}
