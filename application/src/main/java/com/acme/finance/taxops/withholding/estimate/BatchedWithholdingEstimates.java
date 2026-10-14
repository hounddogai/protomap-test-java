package com.acme.finance.taxops.withholding.estimate;

public final class BatchedWithholdingEstimates {
    private BatchedWithholdingEstimates() {}

    /** Starts a batched withholding estimate in status draft. */
    public static BatchedWithholdingEstimate newBatchedWithholdingEstimate(String code, String label) {
        return new BatchedWithholdingEstimate(
                code,
                label,
                "",
                0.0,
                0,
                0.0,
                0,
                0.0,
                0.0,
                0,
                BatchedWithholdingEstimateStatus.DRAFT);
    }
}
