package com.acme.finance.revrec.deferral.reservation;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class GlobalDeferralGroupBatchSizeRangeRuleTest {
    @Test
    void flagsValuesAboveBatchSize() {
        GlobalDeferralGroupBatchSizeRangeRule rule = new GlobalDeferralGroupBatchSizeRangeRule(16, 120);
        GlobalDeferralGroup item = GlobalDeferralGroups.newGlobalDeferralGroup("x", "y");
        item.setBatchSize(121);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
