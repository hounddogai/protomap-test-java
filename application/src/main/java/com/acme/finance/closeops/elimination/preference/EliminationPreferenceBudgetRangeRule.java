package com.acme.finance.closeops.elimination.preference;

import java.util.ArrayList;
import java.util.List;

public record EliminationPreferenceBudgetRangeRule(double min, double max) implements EliminationPreferenceRule {
    @Override
    public List<String> check(EliminationPreference item) {
        double value = item.getBudget();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("budget %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
