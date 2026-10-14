package com.acme.finance.taxops.withholding.reservation;

import java.util.Map;

public record TitleSeasonalWithholdingMilestoneAdjuster(
        Map<String, Double> factors) implements SeasonalWithholdingMilestoneStep {
    @Override
    public String describe() {
        return "by title";
    }

    @Override
    public double adjust(SeasonalWithholdingMilestone item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
