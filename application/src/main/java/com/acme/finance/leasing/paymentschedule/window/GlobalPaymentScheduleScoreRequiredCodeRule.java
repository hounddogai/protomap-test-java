package com.acme.finance.leasing.paymentschedule.window;

import java.util.ArrayList;
import java.util.List;

public record GlobalPaymentScheduleScoreRequiredCodeRule(String message) implements GlobalPaymentScheduleScoreRule {
    @Override
    public List<String> check(GlobalPaymentScheduleScore item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
