package com.acme.finance.regreport.submission.summary;

import java.util.Map;

public record LabelSubmissionSummaryAdjuster(Map<String, Double> factors) implements SubmissionSummaryFactor {
    @Override
    public String describe() {
        return "by label";
    }

    @Override
    public double adjust(SubmissionSummary item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
