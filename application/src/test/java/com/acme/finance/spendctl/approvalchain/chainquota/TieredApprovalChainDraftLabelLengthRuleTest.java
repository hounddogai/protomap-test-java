package com.acme.finance.spendctl.approvalchain.chainquota;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TieredApprovalChainDraftLabelLengthRuleTest {
    @Test
    void flagsALongLabel() {
        TieredApprovalChainDraftLabelLengthRule rule = new TieredApprovalChainDraftLabelLengthRule(120);
        TieredApprovalChainDraft item = TieredApprovalChainDrafts.newTieredApprovalChainDraft("x", "y");
        item.setLabel("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLabel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
