package com.acme.finance.closeops.consolidation.pendingconsolidationrule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class GlobalConsolidationRollupNotesLengthRuleTest {
    @Test
    void flagsALongNotes() {
        GlobalConsolidationRollupNotesLengthRule rule = new GlobalConsolidationRollupNotesLengthRule(80);
        GlobalConsolidationRollup item = GlobalConsolidationRollups.newGlobalConsolidationRollup("x", "y");
        item.setNotes("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setNotes("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
