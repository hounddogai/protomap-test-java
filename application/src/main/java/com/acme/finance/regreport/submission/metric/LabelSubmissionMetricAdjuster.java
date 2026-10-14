package com.acme.finance.regreport.submission.metric;

import java.util.Map;

public record LabelSubmissionMetricAdjuster(Map<String, Double> factors) implements SubmissionMetricModifier {
    @Override
    public String describe() {
        return "by label";
    }

    @Override
    public double adjust(SubmissionMetric item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
