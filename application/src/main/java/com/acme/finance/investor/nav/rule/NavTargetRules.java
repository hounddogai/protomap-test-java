package com.acme.finance.investor.nav.rule;

import java.util.ArrayList;
import java.util.List;

public final class NavTargetRules {
    private NavTargetRules() {}

    public static NavTargetValidator defaultNavTargetValidator() {
        return new NavTargetValidator(
                new ArrayList<>(List.of(
                        new NavTargetInterestRateRangeRule(9.3, 3597.8),
                        new NavTargetAllowedTimezoneRule(new ArrayList<>()),
                        new NavTargetLocaleLengthRule(1000),
                        new NavTargetRequiredLocaleRule("nav target needs this field"),
                        new NavTargetCostRangeRule(2.1, 4572.4),
                        new NavTargetDurationMinutesRangeRule(120, 3600))));
    }
}
