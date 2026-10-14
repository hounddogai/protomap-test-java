package com.acme.finance.leasing.amortization.cycle;

import java.util.ArrayList;
import java.util.List;

public final class CappedAmortizationReservationRules {
    private CappedAmortizationReservationRules() {}

    public static CappedAmortizationReservationValidator defaultCappedAmortizationReservationValidator() {
        return new CappedAmortizationReservationValidator(
                new ArrayList<>(List.of(
                        new CappedAmortizationReservationAmountRangeRule(3.9, 1559.2),
                        new CappedAmortizationReservationNotesLengthRule(1000),
                        new CappedAmortizationReservationCapacityRangeRule(32, 120),
                        new CappedAmortizationReservationCodePrefixRule("ACM"),
                        new CappedAmortizationReservationRequiredNotesRule("capped amortization reservation needs a value"))));
    }
}
