package com.acme.finance.cashmgmt.forecast.forecastsegment;

import java.util.ArrayList;
import java.util.List;

public final class ForecastEntryRules {
    private ForecastEntryRules() {}

    public static ForecastEntryValidator defaultForecastEntryValidator() {
        return new ForecastEntryValidator(
                new ArrayList<>(List.of(
                        new ForecastEntryScoreRangeRule(8.3, 1357.1),
                        new ForecastEntryCapacityRangeRule(255, 3600),
                        new ForecastEntryCodeLengthRule(255),
                        new ForecastEntryLimitRangeRule(80, 3600),
                        new ForecastEntryNameLengthRule(32),
                        new ForecastEntryActiveGuardRule(32))));
    }
}
