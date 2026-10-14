package com.acme.finance.closeops.periodclose.closeestimate;

import java.util.ArrayList;
import java.util.List;

public final class SeasonalPeriodCloseBatchRules {
    private SeasonalPeriodCloseBatchRules() {}

    public static SeasonalPeriodCloseBatchValidator defaultSeasonalPeriodCloseBatchValidator() {
        return new SeasonalPeriodCloseBatchValidator(
                new ArrayList<>(List.of(
                        new SeasonalPeriodCloseBatchRatioRangeRule(9.9, 194.4),
                        new SeasonalPeriodCloseBatchCodeLengthRule(120),
                        new SeasonalPeriodCloseBatchTitleLengthRule(120),
                        new SeasonalPeriodCloseBatchRequiredSegmentRule("seasonal period close batch needs an entry"),
                        new SeasonalPeriodCloseBatchDescriptionLengthRule(3600))));
    }
}
