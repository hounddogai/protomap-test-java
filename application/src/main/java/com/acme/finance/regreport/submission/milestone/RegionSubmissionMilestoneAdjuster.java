package com.acme.finance.regreport.submission.milestone;

import java.util.Map;

public record RegionSubmissionMilestoneAdjuster(Map<String, Double> factors) implements SubmissionMilestoneAdjuster {
    @Override
    public String describe() {
        return "by region";
    }

    @Override
    public double adjust(SubmissionMilestone item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
