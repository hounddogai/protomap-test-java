package com.acme.finance.spendctl.receipt.review;

import java.util.ArrayList;
import java.util.List;

public record PrimaryReceiptReviewRequiredLabelRule(String message) implements PrimaryReceiptReviewRule {
    @Override
    public List<String> check(PrimaryReceiptReview item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
