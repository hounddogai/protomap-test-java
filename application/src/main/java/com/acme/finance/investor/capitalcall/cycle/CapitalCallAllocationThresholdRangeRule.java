package com.acme.finance.investor.capitalcall.cycle;

import java.util.ArrayList;
import java.util.List;

public record CapitalCallAllocationThresholdRangeRule(double min, double max) implements CapitalCallAllocationRule {
    @Override
    public List<String> check(CapitalCallAllocation item) {
        double value = item.getThreshold();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("threshold %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
