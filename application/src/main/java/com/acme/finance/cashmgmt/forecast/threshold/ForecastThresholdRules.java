package com.acme.finance.cashmgmt.forecast.threshold;

import java.util.ArrayList;
import java.util.List;

public final class ForecastThresholdRules {
    private ForecastThresholdRules() {}

    public static ForecastThresholdValidator defaultForecastThresholdValidator() {
        return new ForecastThresholdValidator(
                new ArrayList<>(List.of(
                        new ForecastThresholdCreatedAtRangeRule(64, 3600),
                        new ForecastThresholdCodeLengthRule(1000),
                        new ForecastThresholdLedgerCodeLengthRule(3600))));
    }
}
