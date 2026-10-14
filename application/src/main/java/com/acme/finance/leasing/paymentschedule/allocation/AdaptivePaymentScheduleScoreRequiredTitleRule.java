package com.acme.finance.leasing.paymentschedule.allocation;

import java.util.ArrayList;
import java.util.List;

public record AdaptivePaymentScheduleScoreRequiredTitleRule(
        String message) implements AdaptivePaymentScheduleScoreRule {
    @Override
    public List<String> check(AdaptivePaymentScheduleScore item) {
        if ("".equals(item.getTitle().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
