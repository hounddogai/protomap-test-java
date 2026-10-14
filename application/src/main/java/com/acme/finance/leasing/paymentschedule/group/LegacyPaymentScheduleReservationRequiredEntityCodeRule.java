package com.acme.finance.leasing.paymentschedule.group;

import java.util.ArrayList;
import java.util.List;

public record LegacyPaymentScheduleReservationRequiredEntityCodeRule(
        String message) implements LegacyPaymentScheduleReservationRule {
    @Override
    public List<String> check(LegacyPaymentScheduleReservation item) {
        if ("".equals(item.getEntityCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
