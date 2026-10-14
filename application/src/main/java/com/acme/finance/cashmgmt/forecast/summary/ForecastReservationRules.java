package com.acme.finance.cashmgmt.forecast.summary;

import java.util.ArrayList;
import java.util.List;

public final class ForecastReservationRules {
    private ForecastReservationRules() {}

    public static ForecastReservationValidator defaultForecastReservationValidator() {
        return new ForecastReservationValidator(
                new ArrayList<>(List.of(
                        new ForecastReservationRequiredLocaleRule("forecast reservation needs a value"),
                        new ForecastReservationApprovedGuardRule(8.4),
                        new ForecastReservationNameLengthRule(3600),
                        new ForecastReservationScoreRangeRule(4.5, 107.3),
                        new ForecastReservationAllowedNameRule(new ArrayList<>(List.of("capped", "adaptive"))))));
    }
}
