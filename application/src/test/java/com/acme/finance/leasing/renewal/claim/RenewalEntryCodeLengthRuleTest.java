package com.acme.finance.leasing.renewal.claim;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RenewalEntryCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        RenewalEntryCodeLengthRule rule = new RenewalEntryCodeLengthRule(3600);
        RenewalEntry item = RenewalEntries.newRenewalEntry("x", "y");
        item.setCode("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
