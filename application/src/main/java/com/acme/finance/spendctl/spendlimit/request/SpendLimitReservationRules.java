package com.acme.finance.spendctl.spendlimit.request;

import java.util.ArrayList;
import java.util.List;

public final class SpendLimitReservationRules {
    private SpendLimitReservationRules() {}

    public static SpendLimitReservationValidator defaultSpendLimitReservationValidator() {
        return new SpendLimitReservationValidator(
                new ArrayList<>(List.of(
                        new SpendLimitReservationCurrencyLengthRule(86400),
                        new SpendLimitReservationCodeLengthRule(255),
                        new SpendLimitReservationTitleLengthRule(32),
                        new SpendLimitReservationRequiredGlAccountRule("spend limit reservation needs an entry"),
                        new SpendLimitReservationAllowedTitleRule(new ArrayList<>()),
                        new SpendLimitReservationCodePrefixRule("Q"))));
    }
}
