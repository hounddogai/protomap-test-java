package com.acme.finance.spendctl.approvalchain.assignment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ApprovalChainRuleVersionRangeRuleTest {
    @Test
    void flagsValuesAboveVersion() {
        ApprovalChainRuleVersionRangeRule rule = new ApprovalChainRuleVersionRangeRule(16, 32);
        ApprovalChainRule item = ApprovalChainRules.newApprovalChainRule("x", "y");
        item.setVersion(33);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
