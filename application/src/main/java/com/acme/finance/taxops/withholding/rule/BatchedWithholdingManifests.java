package com.acme.finance.taxops.withholding.rule;

public final class BatchedWithholdingManifests {
    private BatchedWithholdingManifests() {}

    /** Starts a batched withholding manifest in status proposed. */
    public static BatchedWithholdingManifest newBatchedWithholdingManifest(String code, String title) {
        return new BatchedWithholdingManifest(code, title, 0, 0.0, 0.0, 0, BatchedWithholdingManifestStatus.PROPOSED);
    }
}
