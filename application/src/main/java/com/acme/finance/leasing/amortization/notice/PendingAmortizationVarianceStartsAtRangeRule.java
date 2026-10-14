package com.acme.finance.leasing.amortization.notice;

import java.util.ArrayList;
import java.util.List;

public record PendingAmortizationVarianceStartsAtRangeRule(
        int min,
        int max) implements PendingAmortizationVarianceRule {
    @Override
    public List<String> check(PendingAmortizationVariance item) {
        int value = item.getStartsAt();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("starts at %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("starts at %s is above %s", value, max));
        }
        return problems;
    }
}
