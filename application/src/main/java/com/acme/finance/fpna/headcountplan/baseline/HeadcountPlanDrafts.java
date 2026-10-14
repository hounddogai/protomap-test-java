package com.acme.finance.fpna.headcountplan.baseline;

public final class HeadcountPlanDrafts {
    private HeadcountPlanDrafts() {}

    /** Starts a headcount plan draft in status draft. */
    public static HeadcountPlanDraft newHeadcountPlanDraft(String code, String title) {
        return new HeadcountPlanDraft(code, title, 0, "", 0, 0, 0.0, 0, false, "", 0.0, HeadcountPlanDraftStatus.DRAFT);
    }
}
