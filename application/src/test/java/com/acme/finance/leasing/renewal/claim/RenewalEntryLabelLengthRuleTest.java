package com.acme.finance.leasing.renewal.claim;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RenewalEntryLabelLengthRuleTest {
    @Test
    void flagsALongLabel() {
        RenewalEntryLabelLengthRule rule = new RenewalEntryLabelLengthRule(64);
        RenewalEntry item = RenewalEntries.newRenewalEntry("x", "y");
        item.setLabel("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLabel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
