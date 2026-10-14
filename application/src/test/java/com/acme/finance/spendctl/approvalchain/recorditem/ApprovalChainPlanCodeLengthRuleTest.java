package com.acme.finance.spendctl.approvalchain.recorditem;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ApprovalChainPlanCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        ApprovalChainPlanCodeLengthRule rule = new ApprovalChainPlanCodeLengthRule(120);
        ApprovalChainPlan item = ApprovalChainPlans.newApprovalChainPlan("x", "y");
        item.setCode("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
