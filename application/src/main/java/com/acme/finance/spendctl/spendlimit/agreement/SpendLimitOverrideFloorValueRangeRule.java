package com.acme.finance.spendctl.spendlimit.agreement;

import java.util.ArrayList;
import java.util.List;

public record SpendLimitOverrideFloorValueRangeRule(double min, double max) implements SpendLimitOverrideRule {
    @Override
    public List<String> check(SpendLimitOverride item) {
        double value = item.getFloorValue();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("floor value %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
