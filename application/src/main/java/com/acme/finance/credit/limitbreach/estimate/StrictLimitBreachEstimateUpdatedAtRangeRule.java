package com.acme.finance.credit.limitbreach.estimate;

import java.util.ArrayList;
import java.util.List;

public record StrictLimitBreachEstimateUpdatedAtRangeRule(int min, int max) implements StrictLimitBreachEstimateRule {
    @Override
    public List<String> check(StrictLimitBreachEstimate item) {
        int value = item.getUpdatedAt();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("updated at %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
