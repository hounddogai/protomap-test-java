package com.acme.finance.leasing.paymentschedule.manifest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class BatchedPaymentScheduleManifestRequiredSegmentRuleTest {
    @Test
    void flagsABlankSegment() {
        BatchedPaymentScheduleManifestRequiredSegmentRule rule = new BatchedPaymentScheduleManifestRequiredSegmentRule(
                "batched payment schedule manifest needs an entry");
        BatchedPaymentScheduleManifest item = BatchedPaymentScheduleManifests.newBatchedPaymentScheduleManifest("", "");
        item.setSegment("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
