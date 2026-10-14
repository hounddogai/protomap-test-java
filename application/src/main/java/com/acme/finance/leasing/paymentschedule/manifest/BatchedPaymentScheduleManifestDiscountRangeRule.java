package com.acme.finance.leasing.paymentschedule.manifest;

import java.util.ArrayList;
import java.util.List;

public record BatchedPaymentScheduleManifestDiscountRangeRule(
        double min,
        double max) implements BatchedPaymentScheduleManifestRule {
    @Override
    public List<String> check(BatchedPaymentScheduleManifest item) {
        double value = item.getDiscount();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("discount %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
