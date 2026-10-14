package com.acme.finance.spendctl.receipt.review;

import java.util.ArrayList;
import java.util.List;

public record WeightedReceiptRuleGraceDaysRangeRule(int min, int max) implements WeightedReceiptRuleRule {
    @Override
    public List<String> check(WeightedReceiptRule item) {
        int value = item.getGraceDays();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("grace days %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
