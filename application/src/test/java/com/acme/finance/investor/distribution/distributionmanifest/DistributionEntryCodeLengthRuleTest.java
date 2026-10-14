package com.acme.finance.investor.distribution.distributionmanifest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DistributionEntryCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        DistributionEntryCodeLengthRule rule = new DistributionEntryCodeLengthRule(255);
        DistributionEntry item = DistributionEntries.newDistributionEntry("x", "y");
        item.setCode("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
