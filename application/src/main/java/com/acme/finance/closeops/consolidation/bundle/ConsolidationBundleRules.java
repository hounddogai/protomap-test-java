package com.acme.finance.closeops.consolidation.bundle;

import java.util.ArrayList;
import java.util.List;

public final class ConsolidationBundleRules {
    private ConsolidationBundleRules() {}

    public static ConsolidationBundleValidator defaultConsolidationBundleValidator() {
        return new ConsolidationBundleValidator(
                new ArrayList<>(List.of(
                        new ConsolidationBundleRequiredSegmentRule("consolidation bundle needs this field"),
                        new ConsolidationBundleRequiredTitleRule("consolidation bundle needs this field"),
                        new ConsolidationBundleRetriesRangeRule(16, 255),
                        new ConsolidationBundleUpdatedAtRangeRule(86400, 86400))));
    }
}
