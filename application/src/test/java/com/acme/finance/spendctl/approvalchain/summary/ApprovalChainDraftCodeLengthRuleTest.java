package com.acme.finance.spendctl.approvalchain.summary;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ApprovalChainDraftCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        ApprovalChainDraftCodeLengthRule rule = new ApprovalChainDraftCodeLengthRule(255);
        ApprovalChainDraft item = ApprovalChainDrafts.newApprovalChainDraft("x", "y");
        item.setCode("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
