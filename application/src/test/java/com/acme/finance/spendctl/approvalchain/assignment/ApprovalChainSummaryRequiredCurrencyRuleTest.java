package com.acme.finance.spendctl.approvalchain.assignment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ApprovalChainSummaryRequiredCurrencyRuleTest {
    @Test
    void flagsABlankCurrency() {
        ApprovalChainSummaryRequiredCurrencyRule rule = new ApprovalChainSummaryRequiredCurrencyRule("approval chain summary needs an entry");
        ApprovalChainSummary item = ApprovalChainSummaries.newApprovalChainSummary("", "");
        item.setCurrency("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
