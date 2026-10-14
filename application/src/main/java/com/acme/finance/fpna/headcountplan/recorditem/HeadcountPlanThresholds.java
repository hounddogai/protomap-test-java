package com.acme.finance.fpna.headcountplan.recorditem;

public final class HeadcountPlanThresholds {
    private HeadcountPlanThresholds() {}

    /** Starts a headcount plan threshold in status open. */
    public static HeadcountPlanThreshold newHeadcountPlanThreshold(String code, String label) {
        return new HeadcountPlanThreshold(
                code,
                label,
                0.0,
                0,
                "",
                "",
                "",
                0.0,
                "",
                "",
                0,
                HeadcountPlanThresholdStatus.OPEN);
    }
}
