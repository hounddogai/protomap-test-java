package com.acme.finance.spendctl.spendlimit.limitpreference;

import java.util.ArrayList;
import java.util.List;

public record SpendLimitScoreCeilingRangeRule(double min, double max) implements SpendLimitScoreRule {
    @Override
    public List<String> check(SpendLimitScore item) {
        double value = item.getCeiling();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("ceiling %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
