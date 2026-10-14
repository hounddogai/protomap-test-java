package com.acme.finance.spendctl.receipt.review;

import java.util.ArrayList;
import java.util.List;

public record PrimaryReceiptReviewRequiredChecksumRule(String message) implements PrimaryReceiptReviewRule {
    @Override
    public List<String> check(PrimaryReceiptReview item) {
        if ("".equals(item.getChecksum().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
