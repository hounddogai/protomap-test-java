package com.acme.finance.investor.capitalcall.callcycle;

import java.util.ArrayList;
import java.util.List;

public record LenientCapitalCallThresholdQuantityRangeRule(
        int min,
        int max) implements LenientCapitalCallThresholdRule {
    @Override
    public List<String> check(LenientCapitalCallThreshold item) {
        int value = item.getQuantity();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("quantity %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
