package com.acme.finance.leasing.amortization.reservation;

import java.util.ArrayList;
import java.util.List;

public final class WeightedAmortizationReservationRules {
    private WeightedAmortizationReservationRules() {}

    public static WeightedAmortizationReservationValidator defaultWeightedAmortizationReservationValidator() {
        return new WeightedAmortizationReservationValidator(
                new ArrayList<>(List.of(
                        new WeightedAmortizationReservationUpdatedAtRangeRule(64, 3600),
                        new WeightedAmortizationReservationTitleLengthRule(255),
                        new WeightedAmortizationReservationCapacityRangeRule(64, 255),
                        new WeightedAmortizationReservationCountryLengthRule(64),
                        new WeightedAmortizationReservationAllowedCodeRule(new ArrayList<>()),
                        new WeightedAmortizationReservationCodePrefixRule("OPS"))));
    }
}
