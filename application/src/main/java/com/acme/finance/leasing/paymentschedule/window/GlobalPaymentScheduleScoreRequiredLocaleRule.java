package com.acme.finance.leasing.paymentschedule.window;

import java.util.ArrayList;
import java.util.List;

public record GlobalPaymentScheduleScoreRequiredLocaleRule(String message) implements GlobalPaymentScheduleScoreRule {
    @Override
    public List<String> check(GlobalPaymentScheduleScore item) {
        if ("".equals(item.getLocale().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
