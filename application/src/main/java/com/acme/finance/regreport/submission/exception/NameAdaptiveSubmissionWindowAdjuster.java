package com.acme.finance.regreport.submission.exception;

import java.util.Map;

public record NameAdaptiveSubmissionWindowAdjuster(
        Map<String, Double> factors) implements AdaptiveSubmissionWindowStep {
    @Override
    public String describe() {
        return "by name";
    }

    @Override
    public double adjust(AdaptiveSubmissionWindow item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
