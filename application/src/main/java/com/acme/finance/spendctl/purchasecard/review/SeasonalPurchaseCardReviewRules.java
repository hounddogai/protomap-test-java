package com.acme.finance.spendctl.purchasecard.review;

import java.util.ArrayList;
import java.util.List;

public final class SeasonalPurchaseCardReviewRules {
    private SeasonalPurchaseCardReviewRules() {}

    public static SeasonalPurchaseCardReviewValidator defaultSeasonalPurchaseCardReviewValidator() {
        return new SeasonalPurchaseCardReviewValidator(
                new ArrayList<>(List.of(
                        new SeasonalPurchaseCardReviewCodePrefixRule("ACM"),
                        new SeasonalPurchaseCardReviewAllowedLocaleRule(
                                new ArrayList<>(List.of("rolling", "global", "fallback"))),
                        new SeasonalPurchaseCardReviewLocaleLengthRule(3600))));
    }
}
