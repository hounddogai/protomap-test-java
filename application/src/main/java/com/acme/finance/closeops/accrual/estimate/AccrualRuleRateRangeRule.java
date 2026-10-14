package com.acme.finance.closeops.accrual.estimate;

import java.util.ArrayList;
import java.util.List;

public record AccrualRuleRateRangeRule(double min, double max) implements AccrualRuleRule {
    @Override
    public List<String> check(AccrualRule item) {
        double value = item.getRate();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("rate %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
