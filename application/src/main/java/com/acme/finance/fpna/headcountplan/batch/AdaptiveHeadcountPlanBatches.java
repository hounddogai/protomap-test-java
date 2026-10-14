package com.acme.finance.fpna.headcountplan.batch;

public final class AdaptiveHeadcountPlanBatches {
    private AdaptiveHeadcountPlanBatches() {}

    /** Starts a adaptive headcount plan batch in status created. */
    public static AdaptiveHeadcountPlanBatch newAdaptiveHeadcountPlanBatch(String code, String label) {
        return new AdaptiveHeadcountPlanBatch(
                code,
                label,
                "",
                0,
                false,
                0,
                0,
                AdaptiveHeadcountPlanBatchStatus.CREATED);
    }
}
