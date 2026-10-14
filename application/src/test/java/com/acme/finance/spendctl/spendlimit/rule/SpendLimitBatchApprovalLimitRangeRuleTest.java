package com.acme.finance.spendctl.spendlimit.rule;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class SpendLimitBatchApprovalLimitRangeRuleTest {
    @Test
    void flagsValuesAboveApprovalLimit() {
        SpendLimitBatchApprovalLimitRangeRule rule = new SpendLimitBatchApprovalLimitRangeRule(4.3, 1006.7);
        SpendLimitBatch item = SpendLimitBatches.newSpendLimitBatch("x", "y");
        item.setApprovalLimit(1008.2);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
