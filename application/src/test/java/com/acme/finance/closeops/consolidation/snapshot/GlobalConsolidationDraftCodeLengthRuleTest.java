package com.acme.finance.closeops.consolidation.snapshot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class GlobalConsolidationDraftCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        GlobalConsolidationDraftCodeLengthRule rule = new GlobalConsolidationDraftCodeLengthRule(16);
        GlobalConsolidationDraft item = GlobalConsolidationDrafts.newGlobalConsolidationDraft("x", "y");
        item.setCode("x".repeat(17));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
