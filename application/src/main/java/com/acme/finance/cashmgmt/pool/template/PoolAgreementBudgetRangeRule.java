package com.acme.finance.cashmgmt.pool.template;

import java.util.ArrayList;
import java.util.List;

public record PoolAgreementBudgetRangeRule(double min, double max) implements PoolAgreementRule {
    @Override
    public List<String> check(PoolAgreement item) {
        double value = item.getBudget();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("budget %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
