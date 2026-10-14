package com.acme.finance.spendctl.purchasecard.snapshot;

import java.util.ArrayList;
import java.util.List;

public record ScheduledPurchaseCardCheckpointInterestRateRangeRule(
        double min,
        double max) implements ScheduledPurchaseCardCheckpointRule {
    @Override
    public List<String> check(ScheduledPurchaseCardCheckpoint item) {
        double value = item.getInterestRate();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("interest rate %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("interest rate %s is above %s", value, max));
        }
        return problems;
    }
}
