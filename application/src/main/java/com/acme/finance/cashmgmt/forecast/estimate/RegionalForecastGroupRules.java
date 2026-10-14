package com.acme.finance.cashmgmt.forecast.estimate;

import java.util.ArrayList;
import java.util.List;

public final class RegionalForecastGroupRules {
    private RegionalForecastGroupRules() {}

    public static RegionalForecastGroupValidator defaultRegionalForecastGroupValidator() {
        return new RegionalForecastGroupValidator(
                new ArrayList<>(List.of(
                        new RegionalForecastGroupTitleLengthRule(80),
                        new RegionalForecastGroupRequiredTitleRule("regional forecast group needs a value"),
                        new RegionalForecastGroupDurationMinutesRangeRule(1000, 1000),
                        new RegionalForecastGroupCodeLengthRule(16))));
    }
}
