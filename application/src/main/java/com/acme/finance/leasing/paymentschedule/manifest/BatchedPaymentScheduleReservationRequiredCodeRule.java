package com.acme.finance.leasing.paymentschedule.manifest;

import java.util.ArrayList;
import java.util.List;

public record BatchedPaymentScheduleReservationRequiredCodeRule(
        String message) implements BatchedPaymentScheduleReservationRule {
    @Override
    public List<String> check(BatchedPaymentScheduleReservation item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
