package com.acme.finance.spendctl.approvalchain.chainquota;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CappedApprovalChainSummarySequenceRangeRuleTest {
    @Test
    void flagsValuesAboveSequence() {
        CappedApprovalChainSummarySequenceRangeRule rule = new CappedApprovalChainSummarySequenceRangeRule(120, 255);
        CappedApprovalChainSummary item = CappedApprovalChainSummaries.newCappedApprovalChainSummary("x", "y");
        item.setSequence(256);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
