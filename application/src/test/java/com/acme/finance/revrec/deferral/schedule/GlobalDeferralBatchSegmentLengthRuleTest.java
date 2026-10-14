package com.acme.finance.revrec.deferral.schedule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class GlobalDeferralBatchSegmentLengthRuleTest {
    @Test
    void flagsALongSegment() {
        GlobalDeferralBatchSegmentLengthRule rule = new GlobalDeferralBatchSegmentLengthRule(86400);
        GlobalDeferralBatch item = GlobalDeferralBatches.newGlobalDeferralBatch("x", "y");
        item.setSegment("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setSegment("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
