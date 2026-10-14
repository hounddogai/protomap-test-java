package com.acme.finance.closeops.consolidation.snapshot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class GlobalConsolidationDraftRequiredSegmentRuleTest {
    @Test
    void flagsABlankSegment() {
        GlobalConsolidationDraftRequiredSegmentRule rule = new GlobalConsolidationDraftRequiredSegmentRule("global consolidation draft needs an entry");
        GlobalConsolidationDraft item = GlobalConsolidationDrafts.newGlobalConsolidationDraft("", "");
        item.setSegment("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
