package com.acme.finance.leasing.paymentschedule.checkpoint;

import java.util.ArrayList;
import java.util.List;

public record PaymentScheduleCheckpointRequiredContactEmailRule(
        String message) implements PaymentScheduleCheckpointRule {
    @Override
    public List<String> check(PaymentScheduleCheckpoint item) {
        if ("".equals(item.getContactEmail().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
