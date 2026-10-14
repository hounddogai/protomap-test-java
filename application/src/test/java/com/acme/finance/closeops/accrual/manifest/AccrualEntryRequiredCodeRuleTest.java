package com.acme.finance.closeops.accrual.manifest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AccrualEntryRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        AccrualEntryRequiredCodeRule rule = new AccrualEntryRequiredCodeRule("accrual entry needs this field");
        AccrualEntry item = AccrualEntries.newAccrualEntry("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
