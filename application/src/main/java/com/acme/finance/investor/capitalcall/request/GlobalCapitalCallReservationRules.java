package com.acme.finance.investor.capitalcall.request;

import java.util.ArrayList;
import java.util.List;

public final class GlobalCapitalCallReservationRules {
    private GlobalCapitalCallReservationRules() {}

    public static GlobalCapitalCallReservationValidator defaultGlobalCapitalCallReservationValidator() {
        return new GlobalCapitalCallReservationValidator(
                new ArrayList<>(List.of(
                        new GlobalCapitalCallReservationCostRangeRule(0.3, 1234.7),
                        new GlobalCapitalCallReservationTitleLengthRule(80),
                        new GlobalCapitalCallReservationRequiredLocaleRule("global capital call reservation needs this field"))));
    }
}
