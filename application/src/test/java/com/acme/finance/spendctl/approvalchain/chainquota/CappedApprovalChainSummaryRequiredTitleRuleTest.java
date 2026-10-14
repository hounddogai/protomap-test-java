package com.acme.finance.spendctl.approvalchain.chainquota;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CappedApprovalChainSummaryRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        CappedApprovalChainSummaryRequiredTitleRule rule = new CappedApprovalChainSummaryRequiredTitleRule("capped approval chain summary needs a value");
        CappedApprovalChainSummary item = CappedApprovalChainSummaries.newCappedApprovalChainSummary("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
