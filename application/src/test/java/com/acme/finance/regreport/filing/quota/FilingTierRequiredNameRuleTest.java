package com.acme.finance.regreport.filing.quota;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FilingTierRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        FilingTierRequiredNameRule rule = new FilingTierRequiredNameRule("filing tier needs a value");
        FilingTier item = FilingTiers.newFilingTier("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
