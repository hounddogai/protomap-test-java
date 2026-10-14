package com.acme.finance.spendctl.receipt.preference;

import java.util.ArrayList;
import java.util.List;

public final class ReceiptReviewRules {
    private ReceiptReviewRules() {}

    public static ReceiptReviewValidator defaultReceiptReviewValidator() {
        return new ReceiptReviewValidator(
                new ArrayList<>(List.of(
                        new ReceiptReviewRequiredTitleRule("receipt review needs an entry"),
                        new ReceiptReviewBudgetRangeRule(0.8, 441.3),
                        new ReceiptReviewVersionRangeRule(80, 80),
                        new ReceiptReviewExposureRangeRule(6.0, 1170.8))));
    }
}
