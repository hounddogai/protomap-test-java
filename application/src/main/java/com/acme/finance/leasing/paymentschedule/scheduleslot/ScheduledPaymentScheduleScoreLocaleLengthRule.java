package com.acme.finance.leasing.paymentschedule.scheduleslot;

import java.util.ArrayList;
import java.util.List;

public record ScheduledPaymentScheduleScoreLocaleLengthRule(
        int maxLength) implements ScheduledPaymentScheduleScoreRule {
    @Override
    public List<String> check(ScheduledPaymentScheduleScore item) {
        int size = item.getLocale().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("locale is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
