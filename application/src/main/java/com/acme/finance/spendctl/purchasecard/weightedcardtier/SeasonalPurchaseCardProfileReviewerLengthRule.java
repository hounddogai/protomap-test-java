package com.acme.finance.spendctl.purchasecard.weightedcardtier;

import java.util.ArrayList;
import java.util.List;

public record SeasonalPurchaseCardProfileReviewerLengthRule(int maxLength) implements SeasonalPurchaseCardProfileRule {
    @Override
    public List<String> check(SeasonalPurchaseCardProfile item) {
        int size = item.getReviewer().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("reviewer is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
