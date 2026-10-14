package com.acme.finance.closeops.elimination.preference;

import java.util.ArrayList;
import java.util.List;

public final class FallbackEliminationBatchRules {
    private FallbackEliminationBatchRules() {}

    public static FallbackEliminationBatchValidator defaultFallbackEliminationBatchValidator() {
        return new FallbackEliminationBatchValidator(
                new ArrayList<>(List.of(
                        new FallbackEliminationBatchRequiredCurrencyRule("fallback elimination batch needs this field"),
                        new FallbackEliminationBatchCurrencyLengthRule(80),
                        new FallbackEliminationBatchRequiredTitleRule("fallback elimination batch needs a value"),
                        new FallbackEliminationBatchCapacityRangeRule(64, 80),
                        new FallbackEliminationBatchRequiredCodeRule("fallback elimination batch needs a value"))));
    }
}
