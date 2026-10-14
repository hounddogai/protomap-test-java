package com.acme.finance.closeops.elimination.entry;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class EliminationEntryCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        EliminationEntryCodeLengthRule rule = new EliminationEntryCodeLengthRule(3600);
        EliminationEntry item = EliminationEntries.newEliminationEntry("x", "y");
        item.setCode("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
