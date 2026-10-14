package com.acme.finance.leasing.paymentschedule.group;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record LegacyPaymentScheduleReservationCodePrefixRule(
        String prefix) implements LegacyPaymentScheduleReservationRule {
    @Override
    public List<String> check(LegacyPaymentScheduleReservation item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
