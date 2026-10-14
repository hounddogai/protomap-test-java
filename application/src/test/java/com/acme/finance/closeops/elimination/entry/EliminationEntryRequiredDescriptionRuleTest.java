package com.acme.finance.closeops.elimination.entry;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class EliminationEntryRequiredDescriptionRuleTest {
    @Test
    void flagsABlankDescription() {
        EliminationEntryRequiredDescriptionRule rule = new EliminationEntryRequiredDescriptionRule("elimination entry needs a value");
        EliminationEntry item = EliminationEntries.newEliminationEntry("", "");
        item.setDescription("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
