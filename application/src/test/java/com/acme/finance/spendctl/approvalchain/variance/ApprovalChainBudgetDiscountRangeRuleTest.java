package com.acme.finance.spendctl.approvalchain.variance;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ApprovalChainBudgetDiscountRangeRuleTest {
    @Test
    void flagsValuesAboveDiscount() {
        ApprovalChainBudgetDiscountRangeRule rule = new ApprovalChainBudgetDiscountRangeRule(3.7, 465.9);
        ApprovalChainBudget item = ApprovalChainBudgets.newApprovalChainBudget("x", "y");
        item.setDiscount(467.4);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
