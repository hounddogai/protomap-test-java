package com.acme.finance.leasing.paymentschedule.allocation;

import java.util.ArrayList;
import java.util.List;

public record AdaptivePaymentScheduleScoreDurationMinutesRangeRule(
        int min,
        int max) implements AdaptivePaymentScheduleScoreRule {
    @Override
    public List<String> check(AdaptivePaymentScheduleScore item) {
        int value = item.getDurationMinutes();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("duration minutes %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("duration minutes %s is above %s", value, max));
        }
        return problems;
    }
}
