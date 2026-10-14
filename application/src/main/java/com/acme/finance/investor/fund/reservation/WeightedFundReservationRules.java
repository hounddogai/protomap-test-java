package com.acme.finance.investor.fund.reservation;

import java.util.ArrayList;
import java.util.List;

public final class WeightedFundReservationRules {
    private WeightedFundReservationRules() {}

    public static WeightedFundReservationValidator defaultWeightedFundReservationValidator() {
        return new WeightedFundReservationValidator(
                new ArrayList<>(List.of(
                        new WeightedFundReservationCostRangeRule(4.2, 3699.4),
                        new WeightedFundReservationCodeLengthRule(120),
                        new WeightedFundReservationTitleLengthRule(255),
                        new WeightedFundReservationRequiredTitleRule("weighted fund reservation needs an entry"),
                        new WeightedFundReservationAllowedCodeRule(new ArrayList<>()),
                        new WeightedFundReservationCodePrefixRule("OPS"))));
    }
}
