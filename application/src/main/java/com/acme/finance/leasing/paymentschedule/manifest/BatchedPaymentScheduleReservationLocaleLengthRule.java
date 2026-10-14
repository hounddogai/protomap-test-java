package com.acme.finance.leasing.paymentschedule.manifest;

import java.util.ArrayList;
import java.util.List;

public record BatchedPaymentScheduleReservationLocaleLengthRule(
        int maxLength) implements BatchedPaymentScheduleReservationRule {
    @Override
    public List<String> check(BatchedPaymentScheduleReservation item) {
        int size = item.getLocale().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("locale is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
