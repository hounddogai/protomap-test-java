package com.acme.finance.closeops.consolidation.consolidationrule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PrimaryConsolidationDraftLabelLengthRuleTest {
    @Test
    void flagsALongLabel() {
        PrimaryConsolidationDraftLabelLengthRule rule = new PrimaryConsolidationDraftLabelLengthRule(64);
        PrimaryConsolidationDraft item = PrimaryConsolidationDrafts.newPrimaryConsolidationDraft("x", "y");
        item.setLabel("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLabel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
