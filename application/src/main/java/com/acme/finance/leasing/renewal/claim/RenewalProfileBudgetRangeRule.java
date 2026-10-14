package com.acme.finance.leasing.renewal.claim;

import java.util.ArrayList;
import java.util.List;

public record RenewalProfileBudgetRangeRule(double min, double max) implements RenewalProfileRule {
    @Override
    public List<String> check(RenewalProfile item) {
        double value = item.getBudget();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("budget %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
