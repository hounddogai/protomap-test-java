package com.acme.finance.cashmgmt.forecast.target;

import java.util.ArrayList;
import java.util.List;

public final class LenientForecastReservationRules {
    private LenientForecastReservationRules() {}

    public static LenientForecastReservationValidator defaultLenientForecastReservationValidator() {
        return new LenientForecastReservationValidator(
                new ArrayList<>(List.of(
                        new LenientForecastReservationContactEmailLengthRule(80),
                        new LenientForecastReservationRequiredLabelRule("lenient forecast reservation needs a value"),
                        new LenientForecastReservationAllowedTimezoneRule(new ArrayList<>(List.of("pending"))),
                        new LenientForecastReservationRequiredCodeRule("lenient forecast reservation needs a value"),
                        new LenientForecastReservationTimezoneLengthRule(64),
                        new LenientForecastReservationRequiredTimezoneRule("lenient forecast reservation needs this field"))));
    }
}
