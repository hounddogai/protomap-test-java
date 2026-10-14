package com.acme.finance.fpna.driver.forecast;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DriverTierCountryLengthRuleTest {
    @Test
    void flagsALongCountry() {
        DriverTierCountryLengthRule rule = new DriverTierCountryLengthRule(86400);
        DriverTier item = DriverTiers.newDriverTier("x", "y");
        item.setCountry("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCountry("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
