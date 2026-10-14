package com.acme.finance.fpna.headcountplan.draft;

import java.util.ArrayList;

public final class FallbackHeadcountPlanDrafts {
    private FallbackHeadcountPlanDrafts() {}

    /** Starts a fallback headcount plan draft in status new. */
    public static FallbackHeadcountPlanDraft newFallbackHeadcountPlanDraft(String code, String title) {
        return new FallbackHeadcountPlanDraft(
                code,
                title,
                false,
                0,
                0.0,
                new ArrayList<>(),
                false,
                0.0,
                FallbackHeadcountPlanDraftStatus.NEW);
    }
}
