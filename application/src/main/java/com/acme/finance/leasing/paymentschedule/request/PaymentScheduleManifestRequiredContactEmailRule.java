package com.acme.finance.leasing.paymentschedule.request;

import java.util.ArrayList;
import java.util.List;

public record PaymentScheduleManifestRequiredContactEmailRule(String message) implements PaymentScheduleManifestRule {
    @Override
    public List<String> check(PaymentScheduleManifest item) {
        if ("".equals(item.getContactEmail().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
