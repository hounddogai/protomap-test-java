package com.acme.finance.spendctl.policybreach.breachforecast;

import java.util.ArrayList;
import java.util.List;

public record PolicyBreachTierQuantityRangeRule(int min, int max) implements PolicyBreachTierRule {
    @Override
    public List<String> check(PolicyBreachTier item) {
        int value = item.getQuantity();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("quantity %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
