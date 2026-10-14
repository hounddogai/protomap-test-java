package com.acme.finance.investor.capitalcall.tier;

import java.util.ArrayList;
import java.util.List;

public final class CapitalCallForecastRules {
    private CapitalCallForecastRules() {}

    public static CapitalCallForecastValidator defaultCapitalCallForecastValidator() {
        return new CapitalCallForecastValidator(
                new ArrayList<>(List.of(
                        new CapitalCallForecastRequiredGlAccountRule("capital call forecast needs this field"),
                        new CapitalCallForecastRegionLengthRule(255),
                        new CapitalCallForecastCeilingRangeRule(4.4, 2004.4),
                        new CapitalCallForecastRequiredCodeRule("capital call forecast needs an entry"),
                        new CapitalCallForecastRequiredLabelRule("capital call forecast needs an entry"))));
    }
}
