package com.acme.finance.taxops.provision.provisionsummary;

import java.util.ArrayList;
import java.util.List;

public record DefaultProvisionPreferenceBudgetRangeRule(
        double min,
        double max) implements DefaultProvisionPreferenceRule {
    @Override
    public List<String> check(DefaultProvisionPreference item) {
        double value = item.getBudget();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("budget %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
