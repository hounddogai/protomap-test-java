package com.acme.finance.taxops.filing.tier;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FilingTierNameLengthRuleTest {
    @Test
    void flagsALongName() {
        FilingTierNameLengthRule rule = new FilingTierNameLengthRule(3600);
        FilingTier item = FilingTiers.newFilingTier("x", "y");
        item.setName("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setName("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
