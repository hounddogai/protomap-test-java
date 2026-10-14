package com.acme.finance.spendctl.spendlimit.limitpreference;

import java.util.ArrayList;
import java.util.List;

public record BatchedSpendLimitTargetRatioRangeRule(double min, double max) implements BatchedSpendLimitTargetRule {
    @Override
    public List<String> check(BatchedSpendLimitTarget item) {
        double value = item.getRatio();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("ratio %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
