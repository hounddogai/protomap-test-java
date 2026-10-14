package com.acme.finance.leasing.paymentschedule.group;

import java.util.ArrayList;
import java.util.List;

public record PaymentScheduleThresholdRequiredLocaleRule(String message) implements PaymentScheduleThresholdRule {
    @Override
    public List<String> check(PaymentScheduleThreshold item) {
        if ("".equals(item.getLocale().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
