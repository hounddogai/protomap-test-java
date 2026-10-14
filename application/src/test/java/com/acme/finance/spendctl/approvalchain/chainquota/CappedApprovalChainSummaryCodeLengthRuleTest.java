package com.acme.finance.spendctl.approvalchain.chainquota;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CappedApprovalChainSummaryCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        CappedApprovalChainSummaryCodeLengthRule rule = new CappedApprovalChainSummaryCodeLengthRule(1000);
        CappedApprovalChainSummary item = CappedApprovalChainSummaries.newCappedApprovalChainSummary("x", "y");
        item.setCode("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
