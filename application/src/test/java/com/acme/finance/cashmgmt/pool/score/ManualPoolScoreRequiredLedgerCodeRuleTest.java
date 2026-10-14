package com.acme.finance.cashmgmt.pool.score;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ManualPoolScoreRequiredLedgerCodeRuleTest {
    @Test
    void flagsABlankLedgerCode() {
        ManualPoolScoreRequiredLedgerCodeRule rule = new ManualPoolScoreRequiredLedgerCodeRule("manual pool score needs a value");
        ManualPoolScore item = ManualPoolScores.newManualPoolScore("", "");
        item.setLedgerCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
