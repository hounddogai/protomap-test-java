package com.acme.finance.spendctl.receipt.review;

import java.util.ArrayList;
import java.util.List;

public record PrimaryReceiptReviewCreatedAtRangeRule(int min, int max) implements PrimaryReceiptReviewRule {
    @Override
    public List<String> check(PrimaryReceiptReview item) {
        int value = item.getCreatedAt();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("created at %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("created at %s is above %s", value, max));
        }
        return problems;
    }
}
