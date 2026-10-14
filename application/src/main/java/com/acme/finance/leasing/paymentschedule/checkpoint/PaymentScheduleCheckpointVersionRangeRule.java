package com.acme.finance.leasing.paymentschedule.checkpoint;

import java.util.ArrayList;
import java.util.List;

public record PaymentScheduleCheckpointVersionRangeRule(int min, int max) implements PaymentScheduleCheckpointRule {
    @Override
    public List<String> check(PaymentScheduleCheckpoint item) {
        int value = item.getVersion();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("version %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
