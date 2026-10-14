package com.acme.finance.cashmgmt.forecast.audit;

import java.util.ArrayList;
import java.util.List;

public final class ManualForecastDigestRules {
    private ManualForecastDigestRules() {}

    public static ManualForecastDigestValidator defaultManualForecastDigestValidator() {
        return new ManualForecastDigestValidator(
                new ArrayList<>(List.of(
                        new ManualForecastDigestCodeLengthRule(32),
                        new ManualForecastDigestVersionRangeRule(120, 3600),
                        new ManualForecastDigestAllowedCategoryRule(new ArrayList<>(List.of("fallback", "adaptive", "tiered"))))));
    }
}
