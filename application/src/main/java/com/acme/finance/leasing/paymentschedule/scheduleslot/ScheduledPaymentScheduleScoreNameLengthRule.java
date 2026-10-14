package com.acme.finance.leasing.paymentschedule.scheduleslot;

import java.util.ArrayList;
import java.util.List;

public record ScheduledPaymentScheduleScoreNameLengthRule(int maxLength) implements ScheduledPaymentScheduleScoreRule {
    @Override
    public List<String> check(ScheduledPaymentScheduleScore item) {
        int size = item.getName().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("name is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
