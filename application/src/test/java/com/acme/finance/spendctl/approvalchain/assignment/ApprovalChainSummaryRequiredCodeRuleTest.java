package com.acme.finance.spendctl.approvalchain.assignment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ApprovalChainSummaryRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        ApprovalChainSummaryRequiredCodeRule rule = new ApprovalChainSummaryRequiredCodeRule("approval chain summary needs this field");
        ApprovalChainSummary item = ApprovalChainSummaries.newApprovalChainSummary("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
