package com.acme.finance.spendctl.approvalchain.variance;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ApprovalChainBudgetCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        ApprovalChainBudgetCodeLengthRule rule = new ApprovalChainBudgetCodeLengthRule(120);
        ApprovalChainBudget item = ApprovalChainBudgets.newApprovalChainBudget("x", "y");
        item.setCode("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
