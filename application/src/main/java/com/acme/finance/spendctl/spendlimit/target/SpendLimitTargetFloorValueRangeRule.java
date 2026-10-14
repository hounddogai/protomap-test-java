package com.acme.finance.spendctl.spendlimit.target;

import java.util.ArrayList;
import java.util.List;

public record SpendLimitTargetFloorValueRangeRule(double min, double max) implements SpendLimitTargetRule {
    @Override
    public List<String> check(SpendLimitTarget item) {
        double value = item.getFloorValue();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("floor value %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
