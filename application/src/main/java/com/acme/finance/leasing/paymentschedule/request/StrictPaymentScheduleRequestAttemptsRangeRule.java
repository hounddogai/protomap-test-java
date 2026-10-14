package com.acme.finance.leasing.paymentschedule.request;

import java.util.ArrayList;
import java.util.List;

public record StrictPaymentScheduleRequestAttemptsRangeRule(
        int min,
        int max) implements StrictPaymentScheduleRequestRule {
    @Override
    public List<String> check(StrictPaymentScheduleRequest item) {
        int value = item.getAttempts();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("attempts %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("attempts %s is above %s", value, max));
        }
        return problems;
    }
}
