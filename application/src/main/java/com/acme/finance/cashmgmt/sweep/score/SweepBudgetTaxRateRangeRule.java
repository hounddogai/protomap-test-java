package com.acme.finance.cashmgmt.sweep.score;

import java.util.ArrayList;
import java.util.List;

public record SweepBudgetTaxRateRangeRule(double min, double max) implements SweepBudgetRule {
    @Override
    public List<String> check(SweepBudget item) {
        double value = item.getTaxRate();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("tax rate %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
