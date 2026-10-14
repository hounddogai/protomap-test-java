package com.acme.finance.leasing.renewal.assignment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RenewalRollupNameLengthRuleTest {
    @Test
    void flagsALongName() {
        RenewalRollupNameLengthRule rule = new RenewalRollupNameLengthRule(3600);
        RenewalRollup item = RenewalRollups.newRenewalRollup("x", "y");
        item.setName("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setName("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
