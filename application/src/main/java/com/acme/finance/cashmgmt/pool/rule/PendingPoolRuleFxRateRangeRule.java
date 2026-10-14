package com.acme.finance.cashmgmt.pool.rule;

import java.util.ArrayList;
import java.util.List;

public record PendingPoolRuleFxRateRangeRule(double min, double max) implements PendingPoolRuleRule {
    @Override
    public List<String> check(PendingPoolRule item) {
        double value = item.getFxRate();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("fx rate %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
