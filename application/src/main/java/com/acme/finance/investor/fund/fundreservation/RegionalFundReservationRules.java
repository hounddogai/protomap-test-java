package com.acme.finance.investor.fund.fundreservation;

import java.util.ArrayList;
import java.util.List;

public final class RegionalFundReservationRules {
    private RegionalFundReservationRules() {}

    public static RegionalFundReservationValidator defaultRegionalFundReservationValidator() {
        return new RegionalFundReservationValidator(
                new ArrayList<>(List.of(
                        new RegionalFundReservationStartsAtRangeRule(64, 120),
                        new RegionalFundReservationPhoneLengthRule(3600),
                        new RegionalFundReservationNameLengthRule(1000),
                        new RegionalFundReservationRequiredNameRule("regional fund reservation needs a value"),
                        new RegionalFundReservationCodePrefixRule("Q"),
                        new RegionalFundReservationLocaleLengthRule(120))));
    }
}
