package com.acme.finance.leasing.paymentschedule.manifest;

import java.util.ArrayList;
import java.util.List;

public record BatchedPaymentScheduleManifestRequiredSegmentRule(
        String message) implements BatchedPaymentScheduleManifestRule {
    @Override
    public List<String> check(BatchedPaymentScheduleManifest item) {
        if ("".equals(item.getSegment().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
