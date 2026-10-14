package com.acme.finance.regreport.submission.submissionbudget;

import java.util.Map;

public record LabelSubmissionThresholdAdjuster(Map<String, Double> factors) implements SubmissionThresholdStep {
    @Override
    public String describe() {
        return "by label";
    }

    @Override
    public double adjust(SubmissionThreshold item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
