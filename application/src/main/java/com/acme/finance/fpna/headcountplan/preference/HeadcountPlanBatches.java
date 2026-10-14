package com.acme.finance.fpna.headcountplan.preference;

public final class HeadcountPlanBatches {
    private HeadcountPlanBatches() {}

    /** Starts a headcount plan batch in status created. */
    public static HeadcountPlanBatch newHeadcountPlanBatch(String code, String label) {
        return new HeadcountPlanBatch(code, label, 0.0, 0, "", 0, HeadcountPlanBatchStatus.CREATED);
    }
}
