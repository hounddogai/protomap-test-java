package com.acme.finance.closeops.elimination.eliminationpolicy;

import java.util.ArrayList;
import java.util.List;

public final class FallbackEliminationExceptionRules {
    private FallbackEliminationExceptionRules() {}

    public static FallbackEliminationExceptionValidator defaultFallbackEliminationExceptionValidator() {
        return new FallbackEliminationExceptionValidator(
                new ArrayList<>(List.of(
                        new FallbackEliminationExceptionTenorDaysRangeRule(1000, 86400),
                        new FallbackEliminationExceptionBatchSizeRangeRule(32, 3600),
                        new FallbackEliminationExceptionRequiredCodeRule("fallback elimination exception needs an entry"),
                        new FallbackEliminationExceptionRequiredCostCenterRule("fallback elimination exception needs a value"))));
    }
}
