package com.acme.finance.regreport.submission.submissionmetric;

import java.util.Map;

public record SegmentSubmissionBaselineAdjuster(Map<String, Double> factors) implements SubmissionBaselineFactor {
    @Override
    public String describe() {
        return "by segment";
    }

    @Override
    public double adjust(SubmissionBaseline item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
