package com.acme.finance.leasing.paymentschedule.group;

import java.util.ArrayList;
import java.util.List;

public record PaymentScheduleThresholdLocaleLengthRule(int maxLength) implements PaymentScheduleThresholdRule {
    @Override
    public List<String> check(PaymentScheduleThreshold item) {
        int size = item.getLocale().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("locale is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
