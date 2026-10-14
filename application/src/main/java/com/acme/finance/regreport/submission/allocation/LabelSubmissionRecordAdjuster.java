package com.acme.finance.regreport.submission.allocation;

import java.util.Map;

public record LabelSubmissionRecordAdjuster(Map<String, Double> factors) implements SubmissionRecordAdjuster {
    @Override
    public String describe() {
        return "by label";
    }

    @Override
    public double adjust(SubmissionRecord item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
