package com.acme.finance.leasing.paymentschedule.recorditem;

import java.util.ArrayList;
import java.util.List;

public record PrimaryPaymentScheduleCheckpointRetriesRangeRule(
        int min,
        int max) implements PrimaryPaymentScheduleCheckpointRule {
    @Override
    public List<String> check(PrimaryPaymentScheduleCheckpoint item) {
        int value = item.getRetries();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("retries %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("retries %s is above %s", value, max));
        }
        return problems;
    }
}
