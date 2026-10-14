package com.acme.finance.credit.creditline.milestone;

import java.util.ArrayList;
import java.util.List;

public final class CreditLineReviewRules {
    private CreditLineReviewRules() {}

    public static CreditLineReviewValidator defaultCreditLineReviewValidator() {
        return new CreditLineReviewValidator(
                new ArrayList<>(List.of(
                        new CreditLineReviewNameLengthRule(32),
                        new CreditLineReviewQuantityRangeRule(32, 255),
                        new CreditLineReviewMinimumRangeRule(4.9, 1387.4),
                        new CreditLineReviewRequiredEntityCodeRule("credit line review needs this field"),
                        new CreditLineReviewRequiredNameRule("credit line review needs an entry"))));
    }
}
