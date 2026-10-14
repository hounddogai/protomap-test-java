package com.acme.finance.closeops.elimination.draft;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class EliminationRecordRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        EliminationRecordRequiredCodeRule rule = new EliminationRecordRequiredCodeRule("elimination record needs an entry");
        EliminationRecord item = EliminationRecords.newEliminationRecord("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
