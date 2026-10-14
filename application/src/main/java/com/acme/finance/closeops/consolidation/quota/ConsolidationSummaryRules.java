package com.acme.finance.closeops.consolidation.quota;

import java.util.ArrayList;
import java.util.List;

public final class ConsolidationSummaryRules {
    private ConsolidationSummaryRules() {}

    public static ConsolidationSummaryValidator defaultConsolidationSummaryValidator() {
        return new ConsolidationSummaryValidator(
                new ArrayList<>(List.of(
                        new ConsolidationSummaryMarginRangeRule(1.8, 430.3),
                        new ConsolidationSummaryCreatedAtRangeRule(32, 32),
                        new ConsolidationSummaryArchivedGuardRule(0.4),
                        new ConsolidationSummaryRequiredLabelRule("consolidation summary needs an entry"))));
    }
}
