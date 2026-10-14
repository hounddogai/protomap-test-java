package com.acme.finance.leasing.paymentschedule.manifest;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class BatchedPaymentScheduleManifestDiscountRangeRuleTest {
    @Test
    void flagsValuesAboveDiscount() {
        BatchedPaymentScheduleManifestDiscountRangeRule rule = new BatchedPaymentScheduleManifestDiscountRangeRule(1.9, 2159.6);
        BatchedPaymentScheduleManifest item = BatchedPaymentScheduleManifests.newBatchedPaymentScheduleManifest("x", "y");
        item.setDiscount(2161.1);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
