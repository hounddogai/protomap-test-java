package com.acme.finance.taxops.filing.recorditem;

public final class BatchedFilingEstimates {
    private BatchedFilingEstimates() {}

    /** Starts a batched filing estimate in status open. */
    public static BatchedFilingEstimate newBatchedFilingEstimate(String code, String title) {
        return new BatchedFilingEstimate(code, title, "", "", "", 0, BatchedFilingEstimateStatus.OPEN);
    }
}
