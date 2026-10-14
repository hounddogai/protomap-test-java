package com.acme.finance.spendctl.approvalchain.chainquota;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TieredApprovalChainDraftSegmentLengthRuleTest {
    @Test
    void flagsALongSegment() {
        TieredApprovalChainDraftSegmentLengthRule rule = new TieredApprovalChainDraftSegmentLengthRule(86400);
        TieredApprovalChainDraft item = TieredApprovalChainDrafts.newTieredApprovalChainDraft("x", "y");
        item.setSegment("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setSegment("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
