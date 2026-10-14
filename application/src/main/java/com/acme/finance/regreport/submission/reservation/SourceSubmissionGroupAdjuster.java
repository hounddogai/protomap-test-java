package com.acme.finance.regreport.submission.reservation;

import java.util.Map;

public record SourceSubmissionGroupAdjuster(Map<String, Double> factors) implements SubmissionGroupModifier {
    @Override
    public String describe() {
        return "by source";
    }

    @Override
    public double adjust(SubmissionGroup item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
