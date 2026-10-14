package com.acme.finance.revrec.schedule.globalschedulebatch;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PrimaryScheduleBatchNotesLengthRuleTest {
    @Test
    void flagsALongNotes() {
        PrimaryScheduleBatchNotesLengthRule rule = new PrimaryScheduleBatchNotesLengthRule(255);
        PrimaryScheduleBatch item = PrimaryScheduleBatches.newPrimaryScheduleBatch("x", "y");
        item.setNotes("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setNotes("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
