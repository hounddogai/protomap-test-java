package com.acme.finance.fpna.planversion.item;

public final class LegacyPlanVersionDrafts {
    private LegacyPlanVersionDrafts() {}

    /** Starts a legacy plan version draft in status created. */
    public static LegacyPlanVersionDraft newLegacyPlanVersionDraft(String code, String label) {
        return new LegacyPlanVersionDraft(code, label, 0.0, 0.0, "", 0.0, LegacyPlanVersionDraftStatus.CREATED);
    }
}
