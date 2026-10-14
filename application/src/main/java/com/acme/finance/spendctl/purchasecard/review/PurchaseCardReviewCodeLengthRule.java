package com.acme.finance.spendctl.purchasecard.review;

import java.util.ArrayList;
import java.util.List;

public record PurchaseCardReviewCodeLengthRule(int maxLength) implements PurchaseCardReviewRule {
    @Override
    public List<String> check(PurchaseCardReview item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
