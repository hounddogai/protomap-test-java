package com.acme.finance.leasing.paymentschedule.manifest;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record BatchedPaymentScheduleManifestCodePrefixRule(
        String prefix) implements BatchedPaymentScheduleManifestRule {
    @Override
    public List<String> check(BatchedPaymentScheduleManifest item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
