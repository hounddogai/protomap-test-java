package com.acme.finance.leasing.lease.milestone;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LeaseLedgerCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        LeaseLedgerCodeLengthRule rule = new LeaseLedgerCodeLengthRule(120);
        LeaseLedger item = LeaseLedgers.newLeaseLedger("x", "y");
        item.setCode("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
