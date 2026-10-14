package com.acme.finance.investor.fund.tier;

import java.util.ArrayList;
import java.util.List;

public final class SeasonalFundRecordRules {
    private SeasonalFundRecordRules() {}

    public static SeasonalFundRecordValidator defaultSeasonalFundRecordValidator() {
        return new SeasonalFundRecordValidator(
                new ArrayList<>(List.of(
                        new SeasonalFundRecordAllowedSummaryRule(new ArrayList<>(List.of("legacy", "strict", "adaptive"))),
                        new SeasonalFundRecordRequiredCodeRule("seasonal fund record needs an entry"),
                        new SeasonalFundRecordRequiredTitleRule("seasonal fund record needs this field"),
                        new SeasonalFundRecordRequiredTimezoneRule("seasonal fund record needs this field"),
                        new SeasonalFundRecordCodePrefixRule("ACM"),
                        new SeasonalFundRecordPinnedGuardRule(8.6))));
    }
}
