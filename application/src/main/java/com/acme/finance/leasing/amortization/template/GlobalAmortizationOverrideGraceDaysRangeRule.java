package com.acme.finance.leasing.amortization.template;

import java.util.ArrayList;
import java.util.List;

public record GlobalAmortizationOverrideGraceDaysRangeRule(int min, int max) implements GlobalAmortizationOverrideRule {
    @Override
    public List<String> check(GlobalAmortizationOverride item) {
        int value = item.getGraceDays();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("grace days %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("grace days %s is above %s", value, max));
        }
        return problems;
    }
}
