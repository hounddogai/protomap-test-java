package com.acme.finance.spendctl.approvalchain.chainassignment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ApprovalChainOverrideVersionRangeRuleTest {
    @Test
    void flagsValuesAboveVersion() {
        ApprovalChainOverrideVersionRangeRule rule = new ApprovalChainOverrideVersionRangeRule(80, 1000);
        ApprovalChainOverride item = ApprovalChainOverrides.newApprovalChainOverride("x", "y");
        item.setVersion(1001);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
