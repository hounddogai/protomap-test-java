package com.acme.finance.closeops.periodclose.forecast;

import java.util.ArrayList;
import java.util.List;

public final class PeriodCloseForecastRules {
    private PeriodCloseForecastRules() {}

    public static PeriodCloseForecastValidator defaultPeriodCloseForecastValidator() {
        return new PeriodCloseForecastValidator(
                new ArrayList<>(List.of(
                        new PeriodCloseForecastSequenceRangeRule(120, 1000),
                        new PeriodCloseForecastMaximumRangeRule(5.8, 899.1),
                        new PeriodCloseForecastCodeLengthRule(80))));
    }
}
