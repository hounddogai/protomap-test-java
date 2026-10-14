package com.acme.finance.leasing.paymentschedule.scheduleslot;

import java.util.ArrayList;
import java.util.List;

public record ScheduledPaymentScheduleScoreInterestRateRangeRule(
        double min,
        double max) implements ScheduledPaymentScheduleScoreRule {
    @Override
    public List<String> check(ScheduledPaymentScheduleScore item) {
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
