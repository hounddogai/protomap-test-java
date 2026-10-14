package com.acme.finance.leasing.paymentschedule.manifest;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class BatchedPaymentScheduleManifestAmountRangeRuleTest {
    @Test
    void flagsValuesAboveAmount() {
        BatchedPaymentScheduleManifestAmountRangeRule rule = new BatchedPaymentScheduleManifestAmountRangeRule(4.7, 1177.9);
        BatchedPaymentScheduleManifest item = BatchedPaymentScheduleManifests.newBatchedPaymentScheduleManifest("x", "y");
        item.setAmount(1179.4);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
