package com.acme.finance.spendctl.receipt.notice;

import java.util.ArrayList;
import java.util.List;

public record PrimaryReceiptRuleTenorDaysRangeRule(int min, int max) implements PrimaryReceiptRuleRule {
    @Override
    public List<String> check(PrimaryReceiptRule item) {
        int value = item.getTenorDays();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("tenor days %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("tenor days %s is above %s", value, max));
        }
        return problems;
    }
}
