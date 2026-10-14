package com.acme.finance.closeops.consolidation.quota;

import java.util.ArrayList;
import java.util.List;

public final class SeasonalConsolidationRollupRules {
    private SeasonalConsolidationRollupRules() {}

    public static SeasonalConsolidationRollupValidator defaultSeasonalConsolidationRollupValidator() {
        return new SeasonalConsolidationRollupValidator(
                new ArrayList<>(List.of(
                        new SeasonalConsolidationRollupCodePrefixRule("ACM"),
                        new SeasonalConsolidationRollupCodeLengthRule(86400),
                        new SeasonalConsolidationRollupMaximumRangeRule(6.1, 1196.8),
                        new SeasonalConsolidationRollupRatioRangeRule(3.9, 4196.4),
                        new SeasonalConsolidationRollupRequiredCodeRule("seasonal consolidation rollup needs an entry"),
                        new SeasonalConsolidationRollupAllowedTitleRule(new ArrayList<>()))));
    }
}
