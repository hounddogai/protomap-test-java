package com.acme.finance.leasing.rightofuse.allocation;

import java.util.ArrayList;
import java.util.List;

public record ScheduledRightOfUseMetricWeightRangeRule(
        double min,
        double max) implements ScheduledRightOfUseMetricRule {
    @Override
    public List<String> check(ScheduledRightOfUseMetric item) {
        double value = item.getWeight();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("weight %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
