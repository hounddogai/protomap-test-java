package com.acme.finance.fpna.driver.forecast;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class StrictDriverTierRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        StrictDriverTierRequiredNameRule rule = new StrictDriverTierRequiredNameRule("strict driver tier needs this field");
        StrictDriverTier item = StrictDriverTiers.newStrictDriverTier("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
