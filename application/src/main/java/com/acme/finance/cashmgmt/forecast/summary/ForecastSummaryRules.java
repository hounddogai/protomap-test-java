package com.acme.finance.cashmgmt.forecast.summary;

import java.util.ArrayList;
import java.util.List;

public final class ForecastSummaryRules {
    private ForecastSummaryRules() {}

    public static ForecastSummaryValidator defaultForecastSummaryValidator() {
        return new ForecastSummaryValidator(
                new ArrayList<>(List.of(
                        new ForecastSummaryCodePrefixRule("X"),
                        new ForecastSummaryRequiredNameRule("forecast summary needs this field"),
                        new ForecastSummaryNameLengthRule(16),
                        new ForecastSummaryRequiredCostCenterRule("forecast summary needs an entry"))));
    }
}
