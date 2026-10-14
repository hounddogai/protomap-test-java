package com.acme.finance.spendctl.approvalchain.assignment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ApprovalChainSummaryQuantityRangeRuleTest {
    @Test
    void flagsValuesAboveQuantity() {
        ApprovalChainSummaryQuantityRangeRule rule = new ApprovalChainSummaryQuantityRangeRule(120, 120);
        ApprovalChainSummary item = ApprovalChainSummaries.newApprovalChainSummary("x", "y");
        item.setQuantity(121);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
