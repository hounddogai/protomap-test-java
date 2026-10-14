package com.acme.finance.closeops.consolidation.consolidationrule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PrimaryConsolidationDraftCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        PrimaryConsolidationDraftCodeLengthRule rule = new PrimaryConsolidationDraftCodeLengthRule(120);
        PrimaryConsolidationDraft item = PrimaryConsolidationDrafts.newPrimaryConsolidationDraft("x", "y");
        item.setCode("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
