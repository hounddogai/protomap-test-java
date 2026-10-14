package com.acme.finance.leasing.paymentschedule.request;

import java.util.ArrayList;
import java.util.List;

public record StrictPaymentScheduleRequestExposureRangeRule(
        double min,
        double max) implements StrictPaymentScheduleRequestRule {
    @Override
    public List<String> check(StrictPaymentScheduleRequest item) {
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
