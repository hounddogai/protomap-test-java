package com.acme.finance.spendctl.approvalchain.chainoverride;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class BatchedApprovalChainOverrideWindowDaysRangeRuleTest {
    @Test
    void flagsValuesAboveWindowDays() {
        BatchedApprovalChainOverrideWindowDaysRangeRule rule = new BatchedApprovalChainOverrideWindowDaysRangeRule(64, 3600);
        BatchedApprovalChainOverride item = BatchedApprovalChainOverrides.newBatchedApprovalChainOverride("x", "y");
        item.setWindowDays(3601);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
