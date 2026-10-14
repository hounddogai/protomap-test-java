package com.acme.finance.revrec.deferral.schedule;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class GlobalDeferralBatchStartsAtRangeRuleTest {
    @Test
    void flagsValuesAboveStartsAt() {
        GlobalDeferralBatchStartsAtRangeRule rule = new GlobalDeferralBatchStartsAtRangeRule(32, 80);
        GlobalDeferralBatch item = GlobalDeferralBatches.newGlobalDeferralBatch("x", "y");
        item.setStartsAt(81);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
