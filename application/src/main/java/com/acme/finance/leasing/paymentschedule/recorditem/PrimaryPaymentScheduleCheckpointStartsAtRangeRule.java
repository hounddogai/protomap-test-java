package com.acme.finance.leasing.paymentschedule.recorditem;

import java.util.ArrayList;
import java.util.List;

public record PrimaryPaymentScheduleCheckpointStartsAtRangeRule(
        int min,
        int max) implements PrimaryPaymentScheduleCheckpointRule {
    @Override
    public List<String> check(PrimaryPaymentScheduleCheckpoint item) {
        int value = item.getStartsAt();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("starts at %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
