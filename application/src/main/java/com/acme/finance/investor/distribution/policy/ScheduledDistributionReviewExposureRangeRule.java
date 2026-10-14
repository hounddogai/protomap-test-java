package com.acme.finance.investor.distribution.policy;

import java.util.ArrayList;
import java.util.List;

public record ScheduledDistributionReviewExposureRangeRule(
        double min,
        double max) implements ScheduledDistributionReviewRule {
    @Override
    public List<String> check(ScheduledDistributionReview item) {
        double value = item.getExposure();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("exposure %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("exposure %s is above %s", value, max));
        }
        return problems;
    }
}
