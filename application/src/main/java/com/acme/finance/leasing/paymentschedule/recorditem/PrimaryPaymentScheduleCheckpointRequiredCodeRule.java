package com.acme.finance.leasing.paymentschedule.recorditem;

import java.util.ArrayList;
import java.util.List;

public record PrimaryPaymentScheduleCheckpointRequiredCodeRule(
        String message) implements PrimaryPaymentScheduleCheckpointRule {
    @Override
    public List<String> check(PrimaryPaymentScheduleCheckpoint item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
