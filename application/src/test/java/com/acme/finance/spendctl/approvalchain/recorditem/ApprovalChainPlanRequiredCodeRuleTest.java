package com.acme.finance.spendctl.approvalchain.recorditem;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ApprovalChainPlanRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        ApprovalChainPlanRequiredCodeRule rule = new ApprovalChainPlanRequiredCodeRule("approval chain plan needs a value");
        ApprovalChainPlan item = ApprovalChainPlans.newApprovalChainPlan("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
