package com.acme.finance.cashmgmt.forecast.forecastsegment;

import java.util.ArrayList;
import java.util.List;

public final class ManualForecastDraftRules {
    private ManualForecastDraftRules() {}

    public static ManualForecastDraftValidator defaultManualForecastDraftValidator() {
        return new ManualForecastDraftValidator(
                new ArrayList<>(List.of(
                        new ManualForecastDraftRequiredNameRule("manual forecast draft needs a value"),
                        new ManualForecastDraftInterestRateRangeRule(1.9, 1426.0),
                        new ManualForecastDraftRequiredCounterpartyRule("manual forecast draft needs a value"),
                        new ManualForecastDraftLimitRangeRule(16, 120),
                        new ManualForecastDraftNameLengthRule(1000))));
    }
}
