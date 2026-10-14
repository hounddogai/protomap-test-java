package com.acme.finance.cashmgmt.forecast.plan;

import java.util.ArrayList;
import java.util.List;

public final class RegionalForecastMilestoneRules {
    private RegionalForecastMilestoneRules() {}

    public static RegionalForecastMilestoneValidator defaultRegionalForecastMilestoneValidator() {
        return new RegionalForecastMilestoneValidator(
                new ArrayList<>(List.of(
                        new RegionalForecastMilestoneCodeLengthRule(120),
                        new RegionalForecastMilestoneFloorValueRangeRule(2.7, 3539.0),
                        new RegionalForecastMilestoneAllowedCodeRule(new ArrayList<>()))));
    }
}
