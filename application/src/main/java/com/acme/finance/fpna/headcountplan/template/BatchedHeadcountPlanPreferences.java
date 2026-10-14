package com.acme.finance.fpna.headcountplan.template;

public final class BatchedHeadcountPlanPreferences {
    private BatchedHeadcountPlanPreferences() {}

    /** Starts a batched headcount plan preference in status requested. */
    public static BatchedHeadcountPlanPreference newBatchedHeadcountPlanPreference(String code, String label) {
        return new BatchedHeadcountPlanPreference(
                code,
                label,
                "",
                "",
                0,
                0,
                "",
                0,
                "",
                0,
                0,
                BatchedHeadcountPlanPreferenceStatus.REQUESTED);
    }
}
