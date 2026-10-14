package com.acme.finance.spendctl.approvalchain.summary;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ApprovalChainDraftTitleLengthRuleTest {
    @Test
    void flagsALongTitle() {
        ApprovalChainDraftTitleLengthRule rule = new ApprovalChainDraftTitleLengthRule(1000);
        ApprovalChainDraft item = ApprovalChainDrafts.newApprovalChainDraft("x", "y");
        item.setTitle("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTitle("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
