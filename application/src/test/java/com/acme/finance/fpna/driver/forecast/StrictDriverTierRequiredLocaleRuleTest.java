package com.acme.finance.fpna.driver.forecast;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class StrictDriverTierRequiredLocaleRuleTest {
    @Test
    void flagsABlankLocale() {
        StrictDriverTierRequiredLocaleRule rule = new StrictDriverTierRequiredLocaleRule("strict driver tier needs this field");
        StrictDriverTier item = StrictDriverTiers.newStrictDriverTier("", "");
        item.setLocale("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
