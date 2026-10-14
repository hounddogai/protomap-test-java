package com.acme.finance.fpna.headcountplan.bundle;

import java.util.ArrayList;

public final class FallbackHeadcountPlanBudgets {
    private FallbackHeadcountPlanBudgets() {}

    /** Starts a fallback headcount plan budget in status draft. */
    public static FallbackHeadcountPlanBudget newFallbackHeadcountPlanBudget(String code, String title) {
        return new FallbackHeadcountPlanBudget(
                code,
                title,
                "",
                "",
                new ArrayList<>(),
                false,
                0.0,
                "",
                0.0,
                FallbackHeadcountPlanBudgetStatus.DRAFT);
    }
}
