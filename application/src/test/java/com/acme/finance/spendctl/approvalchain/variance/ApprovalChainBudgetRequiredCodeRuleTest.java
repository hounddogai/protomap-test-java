package com.acme.finance.spendctl.approvalchain.variance;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ApprovalChainBudgetRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        ApprovalChainBudgetRequiredCodeRule rule = new ApprovalChainBudgetRequiredCodeRule("approval chain budget needs a value");
        ApprovalChainBudget item = ApprovalChainBudgets.newApprovalChainBudget("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
