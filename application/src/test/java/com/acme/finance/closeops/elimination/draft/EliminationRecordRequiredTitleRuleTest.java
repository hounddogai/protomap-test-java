package com.acme.finance.closeops.elimination.draft;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class EliminationRecordRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        EliminationRecordRequiredTitleRule rule = new EliminationRecordRequiredTitleRule("elimination record needs this field");
        EliminationRecord item = EliminationRecords.newEliminationRecord("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
