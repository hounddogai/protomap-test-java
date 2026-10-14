package com.acme.finance.investor.nav.navoverride;

import java.util.ArrayList;
import java.util.List;

public final class SeasonalNavMappingRules {
    private SeasonalNavMappingRules() {}

    public static SeasonalNavMappingValidator defaultSeasonalNavMappingValidator() {
        return new SeasonalNavMappingValidator(
                new ArrayList<>(List.of(
                        new SeasonalNavMappingTitleLengthRule(120),
                        new SeasonalNavMappingRequiredEntityCodeRule("seasonal nav mapping needs this field"),
                        new SeasonalNavMappingRequiredCodeRule("seasonal nav mapping needs this field"),
                        new SeasonalNavMappingCodePrefixRule("X"))));
    }
}
