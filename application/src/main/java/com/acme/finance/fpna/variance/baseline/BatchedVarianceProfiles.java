package com.acme.finance.fpna.variance.baseline;

public final class BatchedVarianceProfiles {
    private BatchedVarianceProfiles() {}

    /** Starts a batched variance profile in status created. */
    public static BatchedVarianceProfile newBatchedVarianceProfile(String code, String title) {
        return new BatchedVarianceProfile(code, title, "", "", 0, 0.0, "", 0, "", BatchedVarianceProfileStatus.CREATED);
    }
}
