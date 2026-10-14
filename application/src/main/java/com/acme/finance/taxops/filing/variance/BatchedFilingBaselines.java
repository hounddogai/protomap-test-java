package com.acme.finance.taxops.filing.variance;

public final class BatchedFilingBaselines {
    private BatchedFilingBaselines() {}

    /** Starts a batched filing baseline in status open. */
    public static BatchedFilingBaseline newBatchedFilingBaseline(String code, String name) {
        return new BatchedFilingBaseline(
                code,
                name,
                0.0,
                "",
                0,
                0,
                "",
                "",
                "",
                0,
                "",
                BatchedFilingBaselineStatus.OPEN);
    }
}
