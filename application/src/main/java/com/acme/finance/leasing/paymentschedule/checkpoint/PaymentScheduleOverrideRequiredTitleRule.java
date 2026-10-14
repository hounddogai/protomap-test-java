package com.acme.finance.leasing.paymentschedule.checkpoint;

import java.util.ArrayList;
import java.util.List;

public record PaymentScheduleOverrideRequiredTitleRule(String message) implements PaymentScheduleOverrideRule {
    @Override
    public List<String> check(PaymentScheduleOverride item) {
        if ("".equals(item.getTitle().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
