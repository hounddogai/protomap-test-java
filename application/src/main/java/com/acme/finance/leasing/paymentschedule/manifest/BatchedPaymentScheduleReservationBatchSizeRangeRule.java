package com.acme.finance.leasing.paymentschedule.manifest;

import java.util.ArrayList;
import java.util.List;

public record BatchedPaymentScheduleReservationBatchSizeRangeRule(
        int min,
        int max) implements BatchedPaymentScheduleReservationRule {
    @Override
    public List<String> check(BatchedPaymentScheduleReservation item) {
        int value = item.getBatchSize();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("batch size %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
