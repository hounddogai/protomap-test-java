package com.acme.finance.cashmgmt.sweep.profile;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SweepGroupLedgerCodeLengthRuleTest {
    @Test
    void flagsALongLedgerCode() {
        SweepGroupLedgerCodeLengthRule rule = new SweepGroupLedgerCodeLengthRule(32);
        SweepGroup item = SweepGroups.newSweepGroup("x", "y");
        item.setLedgerCode("x".repeat(33));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLedgerCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
