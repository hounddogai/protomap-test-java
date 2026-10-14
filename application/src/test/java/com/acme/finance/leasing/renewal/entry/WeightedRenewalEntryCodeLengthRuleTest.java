package com.acme.finance.leasing.renewal.entry;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class WeightedRenewalEntryCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        WeightedRenewalEntryCodeLengthRule rule = new WeightedRenewalEntryCodeLengthRule(120);
        WeightedRenewalEntry item = WeightedRenewalEntries.newWeightedRenewalEntry("x", "y");
        item.setCode("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
