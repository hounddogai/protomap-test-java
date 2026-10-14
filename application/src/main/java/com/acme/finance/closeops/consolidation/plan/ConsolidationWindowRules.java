package com.acme.finance.closeops.consolidation.plan;

import java.util.ArrayList;
import java.util.List;

public final class ConsolidationWindowRules {
    private ConsolidationWindowRules() {}

    public static ConsolidationWindowValidator defaultConsolidationWindowValidator() {
        return new ConsolidationWindowValidator(
                new ArrayList<>(List.of(
                        new ConsolidationWindowEndsAtRangeRule(16, 1000),
                        new ConsolidationWindowArchivedGuardRule(32),
                        new ConsolidationWindowRequiredSegmentRule("consolidation window needs a value"))));
    }
}
