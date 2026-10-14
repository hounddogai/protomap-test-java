package com.acme.finance.leasing.paymentschedule.manifest;

import java.util.ArrayList;
import java.util.List;

public record BatchedPaymentScheduleReservationRequiredLocaleRule(
        String message) implements BatchedPaymentScheduleReservationRule {
    @Override
    public List<String> check(BatchedPaymentScheduleReservation item) {
        if ("".equals(item.getLocale().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
