package com.acme.finance.leasing.paymentschedule.baseline;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record WeightedPaymentScheduleCheckpointCodePrefixRule(
        String prefix) implements WeightedPaymentScheduleCheckpointRule {
    @Override
    public List<String> check(WeightedPaymentScheduleCheckpoint item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
