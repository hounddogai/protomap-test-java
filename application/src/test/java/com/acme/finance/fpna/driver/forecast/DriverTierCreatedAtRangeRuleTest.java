package com.acme.finance.fpna.driver.forecast;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class DriverTierCreatedAtRangeRuleTest {
    @Test
    void flagsValuesAboveCreatedAt() {
        DriverTierCreatedAtRangeRule rule = new DriverTierCreatedAtRangeRule(1000, 3600);
        DriverTier item = DriverTiers.newDriverTier("x", "y");
        item.setCreatedAt(3601);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
