package com.acme.finance.closeops.elimination.entry;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class EliminationEntryRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        EliminationEntryRequiredNameRule rule = new EliminationEntryRequiredNameRule("elimination entry needs this field");
        EliminationEntry item = EliminationEntries.newEliminationEntry("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
