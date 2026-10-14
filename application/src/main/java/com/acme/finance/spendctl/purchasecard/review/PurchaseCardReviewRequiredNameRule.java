package com.acme.finance.spendctl.purchasecard.review;

import java.util.ArrayList;
import java.util.List;

public record PurchaseCardReviewRequiredNameRule(String message) implements PurchaseCardReviewRule {
    @Override
    public List<String> check(PurchaseCardReview item) {
        if ("".equals(item.getName().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
