package com.acme.finance.spendctl.spendlimit.profile;

import java.util.ArrayList;
import java.util.List;

public final class SpendLimitRequestRules {
    private SpendLimitRequestRules() {}

    public static SpendLimitRequestValidator defaultSpendLimitRequestValidator() {
        return new SpendLimitRequestValidator(
                new ArrayList<>(List.of(
                        new SpendLimitRequestRequiredPhoneRule("spend limit request needs an entry"),
                        new SpendLimitRequestExpiresAtRangeRule(3600, 86400),
                        new SpendLimitRequestPhoneLengthRule(3600),
                        new SpendLimitRequestRequiredCodeRule("spend limit request needs this field"),
                        new SpendLimitRequestTitleLengthRule(3600))));
    }
}
