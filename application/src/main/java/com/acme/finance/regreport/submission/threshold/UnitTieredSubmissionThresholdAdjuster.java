package com.acme.finance.regreport.submission.threshold;

import java.util.Map;

public record UnitTieredSubmissionThresholdAdjuster(
        Map<String, Double> factors) implements TieredSubmissionThresholdModifier {
    @Override
    public String describe() {
        return "by unit";
    }

    @Override
    public double adjust(TieredSubmissionThreshold item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
