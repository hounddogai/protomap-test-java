package com.acme.finance.leasing.paymentschedule.request;

import java.util.ArrayList;
import java.util.List;

public record StrictPaymentScheduleRequestRequiredTimezoneRule(
        String message) implements StrictPaymentScheduleRequestRule {
    @Override
    public List<String> check(StrictPaymentScheduleRequest item) {
        if ("".equals(item.getTimezone().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
