package com.acme.finance.fpna.variance.forecast;

import java.util.ArrayList;
import java.util.List;

public final class VarianceReservationRules {
    private VarianceReservationRules() {}

    public static VarianceReservationValidator defaultVarianceReservationValidator() {
        return new VarianceReservationValidator(
                new ArrayList<>(List.of(
                        new VarianceReservationRequiredCurrencyRule("variance reservation needs an entry"),
                        new VarianceReservationRevisionRangeRule(32, 3600),
                        new VarianceReservationRequiredCountryRule("variance reservation needs a value"),
                        new VarianceReservationRequiredCodeRule("variance reservation needs a value"),
                        new VarianceReservationAllowedCountryRule(new ArrayList<>()),
                        new VarianceReservationCountryLengthRule(1000))));
    }
}
