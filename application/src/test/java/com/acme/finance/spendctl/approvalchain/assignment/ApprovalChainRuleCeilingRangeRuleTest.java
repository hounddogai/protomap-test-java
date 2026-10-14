package com.acme.finance.spendctl.approvalchain.assignment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ApprovalChainRuleCeilingRangeRuleTest {
    @Test
    void flagsValuesAboveCeiling() {
        ApprovalChainRuleCeilingRangeRule rule = new ApprovalChainRuleCeilingRangeRule(6.2, 556.6);
        ApprovalChainRule item = ApprovalChainRules.newApprovalChainRule("x", "y");
        item.setCeiling(558.1);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
