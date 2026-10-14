package com.acme.finance.taxops.taxreturn.template;

import java.util.ArrayList;
import java.util.List;

public final class TaxReturnReservationRules {
    private TaxReturnReservationRules() {}

    public static TaxReturnReservationValidator defaultTaxReturnReservationValidator() {
        return new TaxReturnReservationValidator(
                new ArrayList<>(List.of(
                        new TaxReturnReservationRequiredNameRule("tax return reservation needs this field"),
                        new TaxReturnReservationDurationMinutesRangeRule(120, 3600),
                        new TaxReturnReservationCreatedAtRangeRule(16, 1000),
                        new TaxReturnReservationRequiredCodeRule("tax return reservation needs an entry"),
                        new TaxReturnReservationApprovedGuardRule(255))));
    }
}
