package com.acme.finance.leasing.lease.milestone;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LeaseLedgerNameLengthRuleTest {
    @Test
    void flagsALongName() {
        LeaseLedgerNameLengthRule rule = new LeaseLedgerNameLengthRule(32);
        LeaseLedger item = LeaseLedgers.newLeaseLedger("x", "y");
        item.setName("x".repeat(33));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setName("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
