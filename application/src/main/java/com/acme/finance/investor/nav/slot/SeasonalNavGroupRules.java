package com.acme.finance.investor.nav.slot;

import java.util.ArrayList;
import java.util.List;

public final class SeasonalNavGroupRules {
    private SeasonalNavGroupRules() {}

    public static SeasonalNavGroupValidator defaultSeasonalNavGroupValidator() {
        return new SeasonalNavGroupValidator(
                new ArrayList<>(List.of(
                        new SeasonalNavGroupRequiredSourceRule("seasonal nav group needs this field"),
                        new SeasonalNavGroupRevisionRangeRule(64, 255),
                        new SeasonalNavGroupLimitRangeRule(16, 16))));
    }
}
