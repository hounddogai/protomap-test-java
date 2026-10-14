package com.acme.finance.spendctl.purchasecard.review;

import java.util.ArrayList;
import java.util.List;

public record SeasonalPurchaseCardReviewLocaleLengthRule(int maxLength) implements SeasonalPurchaseCardReviewRule {
    @Override
    public List<String> check(SeasonalPurchaseCardReview item) {
        int size = item.getLocale().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("locale is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
