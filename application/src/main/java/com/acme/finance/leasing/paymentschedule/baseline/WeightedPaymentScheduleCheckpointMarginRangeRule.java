package com.acme.finance.leasing.paymentschedule.baseline;

import java.util.ArrayList;
import java.util.List;

public record WeightedPaymentScheduleCheckpointMarginRangeRule(
        double min,
        double max) implements WeightedPaymentScheduleCheckpointRule {
    @Override
    public List<String> check(WeightedPaymentScheduleCheckpoint item) {
        double value = item.getMargin();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("margin %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("margin %s is above %s", value, max));
        }
        return problems;
    }
}
