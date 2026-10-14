package com.acme.finance.closeops.accrual.estimate;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AccrualBundleBatchSizeRangeRuleTest {
    @Test
    void flagsValuesAboveBatchSize() {
        AccrualBundleBatchSizeRangeRule rule = new AccrualBundleBatchSizeRangeRule(80, 120);
        AccrualBundle item = AccrualBundles.newAccrualBundle("x", "y");
        item.setBatchSize(121);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
