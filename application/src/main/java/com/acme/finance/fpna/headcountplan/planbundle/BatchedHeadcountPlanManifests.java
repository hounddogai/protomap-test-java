package com.acme.finance.fpna.headcountplan.planbundle;

public final class BatchedHeadcountPlanManifests {
    private BatchedHeadcountPlanManifests() {}

    /** Starts a batched headcount plan manifest in status draft. */
    public static BatchedHeadcountPlanManifest newBatchedHeadcountPlanManifest(String code, String label) {
        return new BatchedHeadcountPlanManifest(code, label, 0, 0.0, 0, 0, 0, BatchedHeadcountPlanManifestStatus.DRAFT);
    }
}
