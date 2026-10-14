package com.acme.finance.spendctl.approvalchain.variance;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ApprovalChainBudgetRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        ApprovalChainBudgetRequiredTitleRule rule = new ApprovalChainBudgetRequiredTitleRule("approval chain budget needs this field");
        ApprovalChainBudget item = ApprovalChainBudgets.newApprovalChainBudget("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
