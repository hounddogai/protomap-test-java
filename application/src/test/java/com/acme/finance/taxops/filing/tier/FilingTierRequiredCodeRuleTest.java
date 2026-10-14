package com.acme.finance.taxops.filing.tier;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FilingTierRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        FilingTierRequiredCodeRule rule = new FilingTierRequiredCodeRule("filing tier needs a value");
        FilingTier item = FilingTiers.newFilingTier("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
