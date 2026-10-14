package com.acme.finance.spendctl.approvalchain.summary;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ApprovalChainDraftRequiredContactEmailRuleTest {
    @Test
    void flagsABlankContactEmail() {
        ApprovalChainDraftRequiredContactEmailRule rule = new ApprovalChainDraftRequiredContactEmailRule("approval chain draft needs this field");
        ApprovalChainDraft item = ApprovalChainDrafts.newApprovalChainDraft("", "");
        item.setContactEmail("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
