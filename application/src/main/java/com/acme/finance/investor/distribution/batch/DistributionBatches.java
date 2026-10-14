package com.acme.finance.investor.distribution.batch;

public final class DistributionBatches {
    private DistributionBatches() {}

    /** Starts a distribution batch in status draft. */
    public static DistributionBatch newDistributionBatch(String code, String label) {
        return new DistributionBatch(code, label, "", "", 0.0, 0.0, 0.0, "", 0.0, DistributionBatchStatus.DRAFT);
    }
}
