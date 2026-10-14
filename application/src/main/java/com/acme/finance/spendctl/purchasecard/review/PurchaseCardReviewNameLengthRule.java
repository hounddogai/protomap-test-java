package com.acme.finance.spendctl.purchasecard.review;

import java.util.ArrayList;
import java.util.List;

public record PurchaseCardReviewNameLengthRule(int maxLength) implements PurchaseCardReviewRule {
    @Override
    public List<String> check(PurchaseCardReview item) {
        int size = item.getName().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("name is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
