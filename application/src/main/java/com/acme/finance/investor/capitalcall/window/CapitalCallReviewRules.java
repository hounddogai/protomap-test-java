package com.acme.finance.investor.capitalcall.window;

import java.util.ArrayList;
import java.util.List;

public final class CapitalCallReviewRules {
    private CapitalCallReviewRules() {}

    public static CapitalCallReviewValidator defaultCapitalCallReviewValidator() {
        return new CapitalCallReviewValidator(
                new ArrayList<>(List.of(
                        new CapitalCallReviewTitleLengthRule(1000),
                        new CapitalCallReviewRequiredCodeRule("capital call review needs an entry"),
                        new CapitalCallReviewExpiresAtRangeRule(32, 255),
                        new CapitalCallReviewTenorDaysRangeRule(64, 1000),
                        new CapitalCallReviewRequiredOwnerIdRule("capital call review needs this field"))));
    }
}
