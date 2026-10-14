package com.acme.finance.spendctl.purchasecard.review;

import java.util.ArrayList;
import java.util.List;

public final class PurchaseCardReviewRules {
    private PurchaseCardReviewRules() {}

    public static PurchaseCardReviewValidator defaultPurchaseCardReviewValidator() {
        return new PurchaseCardReviewValidator(
                new ArrayList<>(List.of(
                        new PurchaseCardReviewLedgerCodeLengthRule(1000),
                        new PurchaseCardReviewRequiredNameRule("purchase card review needs a value"),
                        new PurchaseCardReviewCeilingRangeRule(6.9, 694.4),
                        new PurchaseCardReviewNameLengthRule(64),
                        new PurchaseCardReviewCodeLengthRule(120))));
    }
}
