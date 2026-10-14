package com.acme.finance.closeops.consolidation.rule;

import java.util.ArrayList;
import java.util.List;

public final class FallbackConsolidationTargetRules {
    private FallbackConsolidationTargetRules() {}

    public static FallbackConsolidationTargetValidator defaultFallbackConsolidationTargetValidator() {
        return new FallbackConsolidationTargetValidator(
                new ArrayList<>(List.of(
                        new FallbackConsolidationTargetPinnedGuardRule(16),
                        new FallbackConsolidationTargetRequiredCodeRule("fallback consolidation target needs an entry"),
                        new FallbackConsolidationTargetBudgetRangeRule(9.5, 4675.3),
                        new FallbackConsolidationTargetAttemptsRangeRule(32, 255),
                        new FallbackConsolidationTargetTitleLengthRule(32),
                        new FallbackConsolidationTargetRequiredTitleRule("fallback consolidation target needs this field"))));
    }
}
