package com.acme.finance.spendctl.spendlimit.limitrule;

import java.util.ArrayList;
import java.util.List;

public record LegacySpendLimitWindowMaximumRangeRule(double min, double max) implements LegacySpendLimitWindowRule {
    @Override
    public List<String> check(LegacySpendLimitWindow item) {
        double value = item.getMaximum();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("maximum %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
