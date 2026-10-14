package com.acme.finance.cashmgmt.forecast.exception;

import java.util.ArrayList;
import java.util.List;

public final class StrictForecastMetricRules {
    private StrictForecastMetricRules() {}

    public static StrictForecastMetricValidator defaultStrictForecastMetricValidator() {
        return new StrictForecastMetricValidator(
                new ArrayList<>(List.of(
                        new StrictForecastMetricTitleLengthRule(64),
                        new StrictForecastMetricSequenceRangeRule(32, 1000),
                        new StrictForecastMetricInvoiceRefLengthRule(32),
                        new StrictForecastMetricCodeLengthRule(255))));
    }
}
