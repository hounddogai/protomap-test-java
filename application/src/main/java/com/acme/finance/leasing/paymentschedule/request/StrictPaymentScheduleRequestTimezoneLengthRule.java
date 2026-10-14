package com.acme.finance.leasing.paymentschedule.request;

import java.util.ArrayList;
import java.util.List;

public record StrictPaymentScheduleRequestTimezoneLengthRule(
        int maxLength) implements StrictPaymentScheduleRequestRule {
    @Override
    public List<String> check(StrictPaymentScheduleRequest item) {
        int size = item.getTimezone().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("timezone is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
