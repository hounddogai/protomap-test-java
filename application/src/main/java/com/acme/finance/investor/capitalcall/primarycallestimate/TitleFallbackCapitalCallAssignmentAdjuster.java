package com.acme.finance.investor.capitalcall.primarycallestimate;

import java.util.Map;

public record TitleFallbackCapitalCallAssignmentAdjuster(
        Map<String, Double> factors) implements FallbackCapitalCallAssignmentAdjuster {
    @Override
    public String describe() {
        return "by title";
    }

    @Override
    public double adjust(FallbackCapitalCallAssignment item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
