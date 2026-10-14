package com.acme.finance.regreport.filing.quota;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FilingTierRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        FilingTierRequiredCodeRule rule = new FilingTierRequiredCodeRule("filing tier needs an entry");
        FilingTier item = FilingTiers.newFilingTier("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
