package com.acme.finance.taxops.nexus.target;

import java.util.ArrayList;
import java.util.List;

public record NexusRollupDiscountRangeRule(double min, double max) implements NexusRollupRule {
    @Override
    public List<String> check(NexusRollup item) {
        double value = item.getDiscount();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("discount %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
