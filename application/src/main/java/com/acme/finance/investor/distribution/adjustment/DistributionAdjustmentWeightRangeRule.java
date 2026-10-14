package com.acme.finance.investor.distribution.adjustment;

import java.util.ArrayList;
import java.util.List;

public record DistributionAdjustmentWeightRangeRule(double min, double max) implements DistributionAdjustmentRule {
    @Override
    public List<String> check(DistributionAdjustment item) {
        double value = item.getWeight();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("weight %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
