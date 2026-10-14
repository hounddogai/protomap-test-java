package com.acme.finance.cashmgmt.sweep.forecast;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SweepLedgerDescriptionLengthRuleTest {
    @Test
    void flagsALongDescription() {
        SweepLedgerDescriptionLengthRule rule = new SweepLedgerDescriptionLengthRule(32);
        SweepLedger item = SweepLedgers.newSweepLedger("x", "y");
        item.setDescription("x".repeat(33));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setDescription("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
