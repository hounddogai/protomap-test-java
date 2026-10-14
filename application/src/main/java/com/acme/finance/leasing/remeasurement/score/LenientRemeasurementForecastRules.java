package com.acme.finance.leasing.remeasurement.score;

import java.util.ArrayList;
import java.util.List;

public final class LenientRemeasurementForecastRules {
    private LenientRemeasurementForecastRules() {}

    public static LenientRemeasurementForecastValidator defaultLenientRemeasurementForecastValidator() {
        return new LenientRemeasurementForecastValidator(
                new ArrayList<>(List.of(
                        new LenientRemeasurementForecastDurationMinutesRangeRule(32, 3600),
                        new LenientRemeasurementForecastRequiredCodeRule("lenient remeasurement forecast needs a value"),
                        new LenientRemeasurementForecastRequiredTimezoneRule("lenient remeasurement forecast needs a value"),
                        new LenientRemeasurementForecastScoreRangeRule(3.8, 2782.9))));
    }
}
