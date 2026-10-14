package com.acme.finance.investor.distribution.threshold;

import java.util.ArrayList;
import java.util.List;

public record DistributionThresholdFloorValueRangeRule(double min, double max) implements DistributionThresholdRule {
    @Override
    public List<String> check(DistributionThreshold item) {
        double value = item.getFloorValue();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("floor value %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
