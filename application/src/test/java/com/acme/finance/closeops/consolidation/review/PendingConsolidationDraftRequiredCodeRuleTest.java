package com.acme.finance.closeops.consolidation.review;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PendingConsolidationDraftRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        PendingConsolidationDraftRequiredCodeRule rule = new PendingConsolidationDraftRequiredCodeRule("pending consolidation draft needs a value");
        PendingConsolidationDraft item = PendingConsolidationDrafts.newPendingConsolidationDraft("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
