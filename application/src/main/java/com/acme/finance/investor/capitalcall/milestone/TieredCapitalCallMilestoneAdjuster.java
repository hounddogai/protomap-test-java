package com.acme.finance.investor.capitalcall.milestone;

import java.util.List;

public record TieredCapitalCallMilestoneAdjuster(
        List<Double> bounds,
        List<Double> rates) implements CapitalCallMilestoneFactor {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(CapitalCallMilestone item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
