package com.acme.finance.spendctl.receipt.notice;

import java.util.ArrayList;
import java.util.List;

public record DefaultReceiptTemplateWindowDaysRangeRule(int min, int max) implements DefaultReceiptTemplateRule {
    @Override
    public List<String> check(DefaultReceiptTemplate item) {
        int value = item.getWindowDays();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("window days %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("window days %s is above %s", value, max));
        }
        return problems;
    }
}
