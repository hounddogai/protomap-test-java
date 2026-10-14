package com.acme.finance.spendctl.receipt.review;

import java.util.ArrayList;
import java.util.List;

public final class PrimaryReceiptReviewRules {
    private PrimaryReceiptReviewRules() {}

    public static PrimaryReceiptReviewValidator defaultPrimaryReceiptReviewValidator() {
        return new PrimaryReceiptReviewValidator(
                new ArrayList<>(List.of(
                        new PrimaryReceiptReviewCreatedAtRangeRule(16, 1000),
                        new PrimaryReceiptReviewRequiredChecksumRule("primary receipt review needs this field"),
                        new PrimaryReceiptReviewCodeLengthRule(86400),
                        new PrimaryReceiptReviewTitleLengthRule(80),
                        new PrimaryReceiptReviewRequiredLabelRule("primary receipt review needs this field"))));
    }
}
