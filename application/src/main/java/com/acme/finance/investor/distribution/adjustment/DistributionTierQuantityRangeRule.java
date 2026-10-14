package com.acme.finance.investor.distribution.adjustment;

import java.util.ArrayList;
import java.util.List;

public record DistributionTierQuantityRangeRule(int min, int max) implements DistributionTierRule {
    @Override
    public List<String> check(DistributionTier item) {
        int value = item.getQuantity();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("quantity %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
