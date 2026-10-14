package com.acme.finance.regreport.submission.cycle;

import java.util.Map;

public record UnitRegionalSubmissionTierAdjuster(
        Map<String, Double> factors) implements RegionalSubmissionTierModifier {
    @Override
    public String describe() {
        return "by unit";
    }

    @Override
    public double adjust(RegionalSubmissionTier item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
