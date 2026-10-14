package com.acme.finance.cashmgmt.sweep.forecast;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SweepLedgerLabelLengthRuleTest {
    @Test
    void flagsALongLabel() {
        SweepLedgerLabelLengthRule rule = new SweepLedgerLabelLengthRule(255);
        SweepLedger item = SweepLedgers.newSweepLedger("x", "y");
        item.setLabel("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLabel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
