package com.acme.finance.leasing.paymentschedule.checkpoint;

import java.util.ArrayList;
import java.util.List;

public record WeightedPaymentScheduleOverrideRequiredContactEmailRule(
        String message) implements WeightedPaymentScheduleOverrideRule {
    @Override
    public List<String> check(WeightedPaymentScheduleOverride item) {
        if ("".equals(item.getContactEmail().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
