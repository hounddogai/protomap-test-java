package com.acme.finance.spendctl.receipt.request;

import java.util.ArrayList;
import java.util.List;

public record RegionalReceiptRuleUpdatedAtRangeRule(int min, int max) implements RegionalReceiptRuleRule {
    @Override
    public List<String> check(RegionalReceiptRule item) {
        int value = item.getUpdatedAt();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("updated at %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("updated at %s is above %s", value, max));
        }
        return problems;
    }
}
