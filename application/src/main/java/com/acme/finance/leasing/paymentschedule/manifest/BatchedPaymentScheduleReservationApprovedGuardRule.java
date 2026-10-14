package com.acme.finance.leasing.paymentschedule.manifest;

import java.util.ArrayList;
import java.util.List;

public record BatchedPaymentScheduleReservationApprovedGuardRule(
        int limit) implements BatchedPaymentScheduleReservationRule {
    @Override
    public List<String> check(BatchedPaymentScheduleReservation item) {
        if (item.isApproved() && item.getBatchSize() > limit) {
            return new ArrayList<>(List.of(
                    String.format("batch size %s exceeds %s while approved", item.getBatchSize(), limit)));
        }
        return new ArrayList<>();
    }
}
