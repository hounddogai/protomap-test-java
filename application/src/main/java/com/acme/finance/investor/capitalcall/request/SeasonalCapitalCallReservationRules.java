package com.acme.finance.investor.capitalcall.request;

import java.util.ArrayList;
import java.util.List;

public final class SeasonalCapitalCallReservationRules {
    private SeasonalCapitalCallReservationRules() {}

    public static SeasonalCapitalCallReservationValidator defaultSeasonalCapitalCallReservationValidator() {
        return new SeasonalCapitalCallReservationValidator(
                new ArrayList<>(List.of(
                        new SeasonalCapitalCallReservationCodePrefixRule("REF"),
                        new SeasonalCapitalCallReservationStartsAtRangeRule(32, 64),
                        new SeasonalCapitalCallReservationMaximumRangeRule(8.0, 598.7))));
    }
}
