package com.acme.finance.credit.covenant.tier;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TieredCovenantMilestoneLedgerCodeLengthRuleTest {
    @Test
    void flagsALongLedgerCode() {
        TieredCovenantMilestoneLedgerCodeLengthRule rule = new TieredCovenantMilestoneLedgerCodeLengthRule(86400);
        TieredCovenantMilestone item = TieredCovenantMilestones.newTieredCovenantMilestone("x", "y");
        item.setLedgerCode("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLedgerCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
