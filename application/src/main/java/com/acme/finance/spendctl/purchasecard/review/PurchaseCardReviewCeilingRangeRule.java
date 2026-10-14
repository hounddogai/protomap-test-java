package com.acme.finance.spendctl.purchasecard.review;

import java.util.ArrayList;
import java.util.List;

public record PurchaseCardReviewCeilingRangeRule(double min, double max) implements PurchaseCardReviewRule {
    @Override
    public List<String> check(PurchaseCardReview item) {
        double value = item.getCeiling();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("ceiling %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("ceiling %s is above %s", value, max));
        }
        return problems;
    }
}
