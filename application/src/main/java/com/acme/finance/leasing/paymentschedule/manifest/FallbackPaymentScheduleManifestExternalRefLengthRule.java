package com.acme.finance.leasing.paymentschedule.manifest;

import java.util.ArrayList;
import java.util.List;

public record FallbackPaymentScheduleManifestExternalRefLengthRule(
        int maxLength) implements FallbackPaymentScheduleManifestRule {
    @Override
    public List<String> check(FallbackPaymentScheduleManifest item) {
        int size = item.getExternalRef().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("external ref is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
