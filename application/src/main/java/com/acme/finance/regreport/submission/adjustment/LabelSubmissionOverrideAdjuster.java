package com.acme.finance.regreport.submission.adjustment;

import java.util.Map;

public record LabelSubmissionOverrideAdjuster(Map<String, Double> factors) implements SubmissionOverrideAdjuster {
    @Override
    public String describe() {
        return "by label";
    }

    @Override
    public double adjust(SubmissionOverride item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
