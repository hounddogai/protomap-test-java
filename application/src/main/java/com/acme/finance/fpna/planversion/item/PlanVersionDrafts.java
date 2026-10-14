package com.acme.finance.fpna.planversion.item;

public final class PlanVersionDrafts {
    private PlanVersionDrafts() {}

    /** Starts a plan version draft in status idle. */
    public static PlanVersionDraft newPlanVersionDraft(String code, String label) {
        return new PlanVersionDraft(code, label, false, "", "", 0.0, "", 0, "", 0, "", PlanVersionDraftStatus.IDLE);
    }
}
