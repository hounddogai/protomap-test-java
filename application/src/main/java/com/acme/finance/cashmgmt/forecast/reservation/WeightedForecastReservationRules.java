package com.acme.finance.cashmgmt.forecast.reservation;

import java.util.ArrayList;
import java.util.List;

public final class WeightedForecastReservationRules {
    private WeightedForecastReservationRules() {}

    public static WeightedForecastReservationValidator defaultWeightedForecastReservationValidator() {
        return new WeightedForecastReservationValidator(
                new ArrayList<>(List.of(
                        new WeightedForecastReservationRequiredCodeRule("weighted forecast reservation needs a value"),
                        new WeightedForecastReservationAmountRangeRule(9.2, 1465.6),
                        new WeightedForecastReservationCodeLengthRule(255),
                        new WeightedForecastReservationExternalRefLengthRule(86400),
                        new WeightedForecastReservationTagsLimitRule(120, new ArrayList<>(List.of("batched"))),
                        new WeightedForecastReservationAllowedLabelRule(new ArrayList<>()))));
    }
}
