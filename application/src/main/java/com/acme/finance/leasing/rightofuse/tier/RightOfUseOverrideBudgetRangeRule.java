package com.acme.finance.leasing.rightofuse.tier;

import java.util.ArrayList;
import java.util.List;

public record RightOfUseOverrideBudgetRangeRule(double min, double max) implements RightOfUseOverrideRule {
    @Override
    public List<String> check(RightOfUseOverride item) {
        double value = item.getBudget();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("budget %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
