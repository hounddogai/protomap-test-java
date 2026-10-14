package com.acme.finance.spendctl.spendlimit.overrideitem;

import java.util.ArrayList;
import java.util.List;

public record GlobalSpendLimitOverrideAmountRangeRule(double min, double max) implements GlobalSpendLimitOverrideRule {
    @Override
    public List<String> check(GlobalSpendLimitOverride item) {
        double value = item.getAmount();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("amount %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
