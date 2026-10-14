package com.acme.finance.taxops.nexus.ledger;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ScheduledNexusLedgerLabelLengthRuleTest {
    @Test
    void flagsALongLabel() {
        ScheduledNexusLedgerLabelLengthRule rule = new ScheduledNexusLedgerLabelLengthRule(1000);
        ScheduledNexusLedger item = ScheduledNexusLedgers.newScheduledNexusLedger("x", "y");
        item.setLabel("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLabel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
