package com.acme.finance.cashmgmt.sweep.profile;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SweepGroupRequiredLedgerCodeRuleTest {
    @Test
    void flagsABlankLedgerCode() {
        SweepGroupRequiredLedgerCodeRule rule = new SweepGroupRequiredLedgerCodeRule("sweep group needs an entry");
        SweepGroup item = SweepGroups.newSweepGroup("", "");
        item.setLedgerCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
