package com.acme.finance.taxops.withholding.milestone;

import java.util.Map;

public record CountryPrimaryWithholdingMilestoneAdjuster(
        Map<String, Double> factors) implements PrimaryWithholdingMilestoneFactor {
    @Override
    public String describe() {
        return "by country";
    }

    @Override
    public double adjust(PrimaryWithholdingMilestone item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
