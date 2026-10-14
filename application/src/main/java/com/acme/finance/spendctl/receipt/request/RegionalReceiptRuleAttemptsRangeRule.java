package com.acme.finance.spendctl.receipt.request;

import java.util.ArrayList;
import java.util.List;

public record RegionalReceiptRuleAttemptsRangeRule(int min, int max) implements RegionalReceiptRuleRule {
    @Override
    public List<String> check(RegionalReceiptRule item) {
        int value = item.getAttempts();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("attempts %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("attempts %s is above %s", value, max));
        }
        return problems;
    }
}
