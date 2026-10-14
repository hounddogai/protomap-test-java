package com.acme.finance.spendctl.policybreach.forecast;

import java.util.ArrayList;
import java.util.List;

public record CappedPolicyBreachAdjustmentAmountRangeRule(
        double min,
        double max) implements CappedPolicyBreachAdjustmentRule {
    @Override
    public List<String> check(CappedPolicyBreachAdjustment item) {
        double value = item.getAmount();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("amount %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
