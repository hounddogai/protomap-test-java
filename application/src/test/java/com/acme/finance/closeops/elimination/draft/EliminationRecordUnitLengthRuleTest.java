package com.acme.finance.closeops.elimination.draft;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class EliminationRecordUnitLengthRuleTest {
    @Test
    void flagsALongUnit() {
        EliminationRecordUnitLengthRule rule = new EliminationRecordUnitLengthRule(3600);
        EliminationRecord item = EliminationRecords.newEliminationRecord("x", "y");
        item.setUnit("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setUnit("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
