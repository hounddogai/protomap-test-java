package com.acme.finance.taxops.nexus.baseline;

import java.util.ArrayList;
import java.util.List;

public record NexusBaselineDiscountRangeRule(double min, double max) implements NexusBaselineRule {
    @Override
    public List<String> check(NexusBaseline item) {
        double value = item.getDiscount();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("discount %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("discount %s is above %s", value, max));
        }
        return problems;
    }
}
