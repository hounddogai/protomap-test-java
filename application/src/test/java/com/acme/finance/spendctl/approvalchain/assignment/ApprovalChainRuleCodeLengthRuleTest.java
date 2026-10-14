package com.acme.finance.spendctl.approvalchain.assignment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ApprovalChainRuleCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        ApprovalChainRuleCodeLengthRule rule = new ApprovalChainRuleCodeLengthRule(3600);
        ApprovalChainRule item = ApprovalChainRules.newApprovalChainRule("x", "y");
        item.setCode("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
