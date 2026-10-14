package com.acme.finance.cashmgmt.pool.score;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ManualPoolScoreLedgerCodeLengthRuleTest {
    @Test
    void flagsALongLedgerCode() {
        ManualPoolScoreLedgerCodeLengthRule rule = new ManualPoolScoreLedgerCodeLengthRule(1000);
        ManualPoolScore item = ManualPoolScores.newManualPoolScore("x", "y");
        item.setLedgerCode("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLedgerCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
