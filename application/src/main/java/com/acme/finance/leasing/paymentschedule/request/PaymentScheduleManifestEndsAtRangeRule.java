package com.acme.finance.leasing.paymentschedule.request;

import java.util.ArrayList;
import java.util.List;

public record PaymentScheduleManifestEndsAtRangeRule(int min, int max) implements PaymentScheduleManifestRule {
    @Override
    public List<String> check(PaymentScheduleManifest item) {
        int value = item.getEndsAt();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("ends at %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
