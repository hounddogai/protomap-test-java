package com.acme.finance.spendctl.receipt.review;

import java.util.ArrayList;
import java.util.List;

public record WeightedReceiptRuleNameLengthRule(int maxLength) implements WeightedReceiptRuleRule {
    @Override
    public List<String> check(WeightedReceiptRule item) {
        int size = item.getName().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("name is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
