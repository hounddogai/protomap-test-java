package com.acme.finance.spendctl.approvalchain.chainquota;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TieredApprovalChainDraftRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        TieredApprovalChainDraftRequiredLabelRule rule = new TieredApprovalChainDraftRequiredLabelRule("tiered approval chain draft needs an entry");
        TieredApprovalChainDraft item = TieredApprovalChainDrafts.newTieredApprovalChainDraft("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
