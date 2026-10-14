package com.acme.finance.regreport.submission.exception;

import java.util.Map;

public record SegmentScheduledSubmissionProfileAdjuster(
        Map<String, Double> factors) implements ScheduledSubmissionProfileFactor {
    @Override
    public String describe() {
        return "by segment";
    }

    @Override
    public double adjust(ScheduledSubmissionProfile item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
