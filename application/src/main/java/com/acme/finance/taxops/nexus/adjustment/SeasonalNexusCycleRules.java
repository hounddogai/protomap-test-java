package com.acme.finance.taxops.nexus.adjustment;

import java.util.ArrayList;
import java.util.List;

public final class SeasonalNexusCycleRules {
    private SeasonalNexusCycleRules() {}

    public static SeasonalNexusCycleValidator defaultSeasonalNexusCycleValidator() {
        return new SeasonalNexusCycleValidator(
                new ArrayList<>(List.of(
                        new SeasonalNexusCycleInterestRateRangeRule(5.5, 2779.3),
                        new SeasonalNexusCycleCodePrefixRule("ACM"),
                        new SeasonalNexusCycleCodeLengthRule(80))));
    }
}
