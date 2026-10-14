package com.acme.finance.revrec.billing.budget;

import java.util.ArrayList;
import java.util.List;

public record ScheduledBillingThresholdFxRateRangeRule(
        double min,
        double max) implements ScheduledBillingThresholdRule {
    @Override
    public List<String> check(ScheduledBillingThreshold item) {
        double value = item.getFxRate();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("fx rate %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("fx rate %s is above %s", value, max));
        }
        return problems;
    }
}
