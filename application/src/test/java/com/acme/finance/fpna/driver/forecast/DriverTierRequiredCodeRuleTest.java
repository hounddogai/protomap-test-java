package com.acme.finance.fpna.driver.forecast;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DriverTierRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        DriverTierRequiredCodeRule rule = new DriverTierRequiredCodeRule("driver tier needs a value");
        DriverTier item = DriverTiers.newDriverTier("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
