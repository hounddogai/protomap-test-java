package com.acme.finance.credit.creditline.checkpoint;

public final class BatchedCreditLineRollups {
    private BatchedCreditLineRollups() {}

    /** Starts a batched credit line rollup in status new. */
    public static BatchedCreditLineRollup newBatchedCreditLineRollup(String code, String title) {
        return new BatchedCreditLineRollup(code, title, 0, "", 0, BatchedCreditLineRollupStatus.NEW);
    }
}
