package com.acme.finance.closeops.consolidation.bundle;

import java.util.ArrayList;
import java.util.List;

public final class ConsolidationRollupRules {
    private ConsolidationRollupRules() {}

    public static ConsolidationRollupValidator defaultConsolidationRollupValidator() {
        return new ConsolidationRollupValidator(
                new ArrayList<>(List.of(
                        new ConsolidationRollupBookingDateRangeRule(1000, 3600),
                        new ConsolidationRollupRequiredCodeRule("consolidation rollup needs an entry"),
                        new ConsolidationRollupApprovedGuardRule(80),
                        new ConsolidationRollupRequiredTitleRule("consolidation rollup needs an entry"),
                        new ConsolidationRollupRequiredLocaleRule("consolidation rollup needs a value"))));
    }
}
