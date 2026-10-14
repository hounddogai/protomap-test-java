package com.acme.finance.leasing.paymentschedule.recorditem;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record PrimaryPaymentScheduleCheckpointCodePrefixRule(
        String prefix) implements PrimaryPaymentScheduleCheckpointRule {
    @Override
    public List<String> check(PrimaryPaymentScheduleCheckpoint item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
