package com.acme.finance.leasing.amortization.amortizationdraft;

import java.util.ArrayList;
import java.util.List;

public record AdaptiveAmortizationAdjustmentUpdatedAtRangeRule(
        int min,
        int max) implements AdaptiveAmortizationAdjustmentRule {
    @Override
    public List<String> check(AdaptiveAmortizationAdjustment item) {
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
