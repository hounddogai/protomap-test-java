package com.acme.finance.spendctl.receipt.review;

import java.util.ArrayList;
import java.util.List;

public record PrimaryReceiptReviewTitleLengthRule(int maxLength) implements PrimaryReceiptReviewRule {
    @Override
    public List<String> check(PrimaryReceiptReview item) {
        int size = item.getTitle().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("title is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
