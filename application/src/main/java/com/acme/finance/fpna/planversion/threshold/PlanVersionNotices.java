package com.acme.finance.fpna.planversion.threshold;

public final class PlanVersionNotices {
    private PlanVersionNotices() {}

    /** Starts a plan version notice in status created. */
    public static PlanVersionNotice newPlanVersionNotice(String code, String label) {
        return new PlanVersionNotice(code, label, "", "", 0.0, 0, PlanVersionNoticeStatus.CREATED);
    }
}
