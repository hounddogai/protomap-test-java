package com.acme.finance.fpna.driver.forecast;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class StrictDriverTierRequiredChannelRuleTest {
    @Test
    void flagsABlankChannel() {
        StrictDriverTierRequiredChannelRule rule = new StrictDriverTierRequiredChannelRule("strict driver tier needs this field");
        StrictDriverTier item = StrictDriverTiers.newStrictDriverTier("", "");
        item.setChannel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
