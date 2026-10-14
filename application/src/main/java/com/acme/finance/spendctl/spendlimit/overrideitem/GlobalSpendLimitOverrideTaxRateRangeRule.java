package com.acme.finance.spendctl.spendlimit.overrideitem;

import java.util.ArrayList;
import java.util.List;

public record GlobalSpendLimitOverrideTaxRateRangeRule(double min, double max) implements GlobalSpendLimitOverrideRule {
    @Override
    public List<String> check(GlobalSpendLimitOverride item) {
        double value = item.getTaxRate();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("tax rate %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
