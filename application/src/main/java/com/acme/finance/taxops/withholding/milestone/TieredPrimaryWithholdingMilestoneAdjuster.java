package com.acme.finance.taxops.withholding.milestone;

import java.util.List;

public record TieredPrimaryWithholdingMilestoneAdjuster(
        List<Double> bounds,
        List<Double> rates) implements PrimaryWithholdingMilestoneFactor {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(PrimaryWithholdingMilestone item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
