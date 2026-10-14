package com.acme.finance.spendctl.approvalchain.chainassignment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ApprovalChainOverrideRevisionRangeRuleTest {
    @Test
    void flagsValuesAboveRevision() {
        ApprovalChainOverrideRevisionRangeRule rule = new ApprovalChainOverrideRevisionRangeRule(16, 120);
        ApprovalChainOverride item = ApprovalChainOverrides.newApprovalChainOverride("x", "y");
        item.setRevision(121);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
