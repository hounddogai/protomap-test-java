package com.acme.finance.closeops.accrual.summary;

import java.util.ArrayList;
import java.util.List;

public final class AccrualReservationRules {
    private AccrualReservationRules() {}

    public static AccrualReservationValidator defaultAccrualReservationValidator() {
        return new AccrualReservationValidator(
                new ArrayList<>(List.of(
                        new AccrualReservationRequiredNameRule("accrual reservation needs an entry"),
                        new AccrualReservationWeightRangeRule(4.9, 1590.3),
                        new AccrualReservationCurrencyLengthRule(80),
                        new AccrualReservationTaxRateRangeRule(2.6, 634.0),
                        new AccrualReservationCodeLengthRule(80))));
    }
}
