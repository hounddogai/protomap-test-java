package com.acme.finance.investor.fund.summary;

import java.util.ArrayList;
import java.util.List;

public final class FundReservationRules {
    private FundReservationRules() {}

    public static FundReservationValidator defaultFundReservationValidator() {
        return new FundReservationValidator(
                new ArrayList<>(List.of(
                        new FundReservationRatioRangeRule(5.8, 696.2),
                        new FundReservationUnitLengthRule(3600),
                        new FundReservationCurrencyLengthRule(64),
                        new FundReservationCodeLengthRule(80),
                        new FundReservationCodePrefixRule("ACM"))));
    }
}
