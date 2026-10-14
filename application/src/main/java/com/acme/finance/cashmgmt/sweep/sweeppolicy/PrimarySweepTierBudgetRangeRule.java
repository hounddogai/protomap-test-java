package com.acme.finance.cashmgmt.sweep.sweeppolicy;

import java.util.ArrayList;
import java.util.List;

public record PrimarySweepTierBudgetRangeRule(double min, double max) implements PrimarySweepTierRule {
    @Override
    public List<String> check(PrimarySweepTier item) {
        double value = item.getBudget();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("budget %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
