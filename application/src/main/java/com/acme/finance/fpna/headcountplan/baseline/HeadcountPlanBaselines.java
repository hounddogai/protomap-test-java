package com.acme.finance.fpna.headcountplan.baseline;

public final class HeadcountPlanBaselines {
    private HeadcountPlanBaselines() {}

    /** Starts a headcount plan baseline in status open. */
    public static HeadcountPlanBaseline newHeadcountPlanBaseline(String code, String label) {
        return new HeadcountPlanBaseline(code, label, "", 0.0, 0, "", 0, "", 0.0, HeadcountPlanBaselineStatus.OPEN);
    }
}
