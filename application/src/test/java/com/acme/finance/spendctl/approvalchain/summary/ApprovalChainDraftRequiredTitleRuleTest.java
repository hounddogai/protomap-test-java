package com.acme.finance.spendctl.approvalchain.summary;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ApprovalChainDraftRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        ApprovalChainDraftRequiredTitleRule rule = new ApprovalChainDraftRequiredTitleRule("approval chain draft needs a value");
        ApprovalChainDraft item = ApprovalChainDrafts.newApprovalChainDraft("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
