package com.acme.finance.closeops.accrual.manifest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AccrualEntryCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        AccrualEntryCodeLengthRule rule = new AccrualEntryCodeLengthRule(32);
        AccrualEntry item = AccrualEntries.newAccrualEntry("x", "y");
        item.setCode("x".repeat(33));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
