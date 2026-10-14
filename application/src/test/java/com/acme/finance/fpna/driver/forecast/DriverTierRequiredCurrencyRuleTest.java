package com.acme.finance.fpna.driver.forecast;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DriverTierRequiredCurrencyRuleTest {
    @Test
    void flagsABlankCurrency() {
        DriverTierRequiredCurrencyRule rule = new DriverTierRequiredCurrencyRule("driver tier needs a value");
        DriverTier item = DriverTiers.newDriverTier("", "");
        item.setCurrency("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
