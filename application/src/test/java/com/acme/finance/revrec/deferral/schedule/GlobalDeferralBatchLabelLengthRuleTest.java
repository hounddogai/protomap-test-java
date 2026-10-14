package com.acme.finance.revrec.deferral.schedule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class GlobalDeferralBatchLabelLengthRuleTest {
    @Test
    void flagsALongLabel() {
        GlobalDeferralBatchLabelLengthRule rule = new GlobalDeferralBatchLabelLengthRule(255);
        GlobalDeferralBatch item = GlobalDeferralBatches.newGlobalDeferralBatch("x", "y");
        item.setLabel("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLabel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
