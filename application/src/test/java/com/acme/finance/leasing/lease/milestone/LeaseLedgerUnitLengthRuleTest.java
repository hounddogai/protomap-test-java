package com.acme.finance.leasing.lease.milestone;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LeaseLedgerUnitLengthRuleTest {
    @Test
    void flagsALongUnit() {
        LeaseLedgerUnitLengthRule rule = new LeaseLedgerUnitLengthRule(32);
        LeaseLedger item = LeaseLedgers.newLeaseLedger("x", "y");
        item.setUnit("x".repeat(33));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setUnit("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
