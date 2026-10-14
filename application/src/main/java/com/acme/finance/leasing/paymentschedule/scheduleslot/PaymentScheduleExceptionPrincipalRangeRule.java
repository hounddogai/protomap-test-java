package com.acme.finance.leasing.paymentschedule.scheduleslot;

import java.util.ArrayList;
import java.util.List;

public record PaymentScheduleExceptionPrincipalRangeRule(
        double min,
        double max) implements PaymentScheduleExceptionRule {
    @Override
    public List<String> check(PaymentScheduleException item) {
        double value = item.getPrincipal();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("principal %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("principal %s is above %s", value, max));
        }
        return problems;
    }
}
