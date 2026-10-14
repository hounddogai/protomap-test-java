package com.acme.finance.leasing.paymentschedule.manifest;

import java.util.ArrayList;
import java.util.List;

public final class BatchedPaymentScheduleManifestRules {
    private BatchedPaymentScheduleManifestRules() {}

    public static BatchedPaymentScheduleManifestValidator defaultBatchedPaymentScheduleManifestValidator() {
        return new BatchedPaymentScheduleManifestValidator(
                new ArrayList<>(List.of(
                        new BatchedPaymentScheduleManifestAllowedCodeRule(new ArrayList<>()),
                        new BatchedPaymentScheduleManifestDiscountRangeRule(5.0, 3221.9),
                        new BatchedPaymentScheduleManifestRequiredSegmentRule(
                                "batched payment schedule manifest needs this field"),
                        new BatchedPaymentScheduleManifestCodePrefixRule("X"),
                        new BatchedPaymentScheduleManifestAmountRangeRule(1.6, 2810.2))));
    }
}
