package com.acme.finance.leasing.lease.threshold;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LeaseScoreLedgerCodeLengthRuleTest {
    @Test
    void flagsALongLedgerCode() {
        LeaseScoreLedgerCodeLengthRule rule = new LeaseScoreLedgerCodeLengthRule(64);
        LeaseScore item = LeaseScores.newLeaseScore("x", "y");
        item.setLedgerCode("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLedgerCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
