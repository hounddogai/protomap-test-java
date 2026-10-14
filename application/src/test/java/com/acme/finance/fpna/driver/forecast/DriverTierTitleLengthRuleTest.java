package com.acme.finance.fpna.driver.forecast;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DriverTierTitleLengthRuleTest {
    @Test
    void flagsALongTitle() {
        DriverTierTitleLengthRule rule = new DriverTierTitleLengthRule(255);
        DriverTier item = DriverTiers.newDriverTier("x", "y");
        item.setTitle("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTitle("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
