package com.acme.finance.leasing.paymentschedule.score;

import java.util.ArrayList;
import java.util.List;

public record PaymentScheduleScoreRequiredFiscalPeriodRule(String message) implements PaymentScheduleScoreRule {
    @Override
    public List<String> check(PaymentScheduleScore item) {
        if ("".equals(item.getFiscalPeriod().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
