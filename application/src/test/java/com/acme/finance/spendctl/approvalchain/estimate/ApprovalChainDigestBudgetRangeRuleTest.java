package com.acme.finance.spendctl.approvalchain.estimate;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ApprovalChainDigestBudgetRangeRuleTest {
    @Test
    void flagsValuesAboveBudget() {
        ApprovalChainDigestBudgetRangeRule rule = new ApprovalChainDigestBudgetRangeRule(4.3, 1021.9);
        ApprovalChainDigest item = ApprovalChainDigests.newApprovalChainDigest("x", "y");
        item.setBudget(1023.4);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
