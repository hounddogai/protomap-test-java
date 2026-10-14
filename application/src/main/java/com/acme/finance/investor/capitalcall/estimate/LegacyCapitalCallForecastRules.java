package com.acme.finance.investor.capitalcall.estimate;

import java.util.ArrayList;
import java.util.List;

public final class LegacyCapitalCallForecastRules {
    private LegacyCapitalCallForecastRules() {}

    public static LegacyCapitalCallForecastValidator defaultLegacyCapitalCallForecastValidator() {
        return new LegacyCapitalCallForecastValidator(
                new ArrayList<>(List.of(
                        new LegacyCapitalCallForecastPinnedGuardRule(32),
                        new LegacyCapitalCallForecastAllowedEntityCodeRule(new ArrayList<>(List.of("default", "lenient"))),
                        new LegacyCapitalCallForecastRequiredCurrencyRule("legacy capital call forecast needs an entry"),
                        new LegacyCapitalCallForecastCodeLengthRule(80),
                        new LegacyCapitalCallForecastBookingDateRangeRule(64, 86400),
                        new LegacyCapitalCallForecastCodePrefixRule("ACM"))));
    }
}
