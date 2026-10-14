package com.acme.finance.cashmgmt.sweep.proposal;

import java.util.ArrayList;
import java.util.List;

public record SweepAdjustmentMaximumRangeRule(double min, double max) implements SweepAdjustmentRule {
    @Override
    public List<String> check(SweepAdjustment item) {
        double value = item.getMaximum();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("maximum %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
