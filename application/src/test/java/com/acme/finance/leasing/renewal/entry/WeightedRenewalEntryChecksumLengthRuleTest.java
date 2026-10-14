package com.acme.finance.leasing.renewal.entry;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class WeightedRenewalEntryChecksumLengthRuleTest {
    @Test
    void flagsALongChecksum() {
        WeightedRenewalEntryChecksumLengthRule rule = new WeightedRenewalEntryChecksumLengthRule(32);
        WeightedRenewalEntry item = WeightedRenewalEntries.newWeightedRenewalEntry("x", "y");
        item.setChecksum("x".repeat(33));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setChecksum("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
