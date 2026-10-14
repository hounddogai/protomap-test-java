package com.acme.finance.credit.limitbreach.breachbundle;

import java.util.ArrayList;
import java.util.List;

public final class SeasonalLimitBreachSegmentRules {
    private SeasonalLimitBreachSegmentRules() {}

    public static SeasonalLimitBreachSegmentValidator defaultSeasonalLimitBreachSegmentValidator() {
        return new SeasonalLimitBreachSegmentValidator(
                new ArrayList<>(List.of(
                        new SeasonalLimitBreachSegmentCodeLengthRule(3600),
                        new SeasonalLimitBreachSegmentRequiredCodeRule("seasonal limit breach segment needs an entry"),
                        new SeasonalLimitBreachSegmentSummaryLengthRule(16),
                        new SeasonalLimitBreachSegmentAllowedCodeRule(new ArrayList<>(List.of("legacy"))),
                        new SeasonalLimitBreachSegmentWindowDaysRangeRule(255, 1000),
                        new SeasonalLimitBreachSegmentRequiredLabelRule("seasonal limit breach segment needs an entry"))));
    }
}
