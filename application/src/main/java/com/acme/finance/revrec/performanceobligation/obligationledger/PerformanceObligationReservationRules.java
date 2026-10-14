package com.acme.finance.revrec.performanceobligation.obligationledger;

import java.util.ArrayList;
import java.util.List;

public final class PerformanceObligationReservationRules {
    private PerformanceObligationReservationRules() {}

    public static PerformanceObligationReservationValidator defaultPerformanceObligationReservationValidator() {
        return new PerformanceObligationReservationValidator(
                new ArrayList<>(List.of(
                        new PerformanceObligationReservationApprovedGuardRule(2.1),
                        new PerformanceObligationReservationNameLengthRule(64),
                        new PerformanceObligationReservationRequiredCountryRule(
                                "performance obligation reservation needs an entry"),
                        new PerformanceObligationReservationCountryLengthRule(86400),
                        new PerformanceObligationReservationAllowedCountryRule(new ArrayList<>(List.of("scheduled"))))));
    }
}
