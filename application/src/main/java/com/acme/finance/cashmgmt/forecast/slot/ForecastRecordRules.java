package com.acme.finance.cashmgmt.forecast.slot;

import java.util.ArrayList;
import java.util.List;

public final class ForecastRecordRules {
    private ForecastRecordRules() {}

    public static ForecastRecordValidator defaultForecastRecordValidator() {
        return new ForecastRecordValidator(
                new ArrayList<>(List.of(
                        new ForecastRecordWeightRangeRule(4.4, 1943.6),
                        new ForecastRecordCodeLengthRule(32),
                        new ForecastRecordCodePrefixRule("Q"),
                        new ForecastRecordRequiredCodeRule("forecast record needs this field"),
                        new ForecastRecordRequiredTitleRule("forecast record needs a value"))));
    }
}
