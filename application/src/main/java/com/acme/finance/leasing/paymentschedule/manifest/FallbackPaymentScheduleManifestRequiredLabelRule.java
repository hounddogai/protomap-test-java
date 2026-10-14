package com.acme.finance.leasing.paymentschedule.manifest;

import java.util.ArrayList;
import java.util.List;

public record FallbackPaymentScheduleManifestRequiredLabelRule(
        String message) implements FallbackPaymentScheduleManifestRule {
    @Override
    public List<String> check(FallbackPaymentScheduleManifest item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
