package com.acme.finance.closeops.consolidation.review;

import java.util.ArrayList;
import java.util.List;

public final class FallbackConsolidationRollupRules {
    private FallbackConsolidationRollupRules() {}

    public static FallbackConsolidationRollupValidator defaultFallbackConsolidationRollupValidator() {
        return new FallbackConsolidationRollupValidator(
                new ArrayList<>(List.of(
                        new FallbackConsolidationRollupApprovedGuardRule(7.2),
                        new FallbackConsolidationRollupPriorityRangeRule(32, 32),
                        new FallbackConsolidationRollupRequiredCodeRule("fallback consolidation rollup needs this field"),
                        new FallbackConsolidationRollupUpdatedAtRangeRule(120, 255),
                        new FallbackConsolidationRollupCodePrefixRule("X"),
                        new FallbackConsolidationRollupTitleLengthRule(16))));
    }
}
