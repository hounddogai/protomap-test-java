package com.acme.finance.fpna.driver.proposal;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TieredDriverWindowCountryLengthRuleTest {
    @Test
    void flagsALongCountry() {
        TieredDriverWindowCountryLengthRule rule = new TieredDriverWindowCountryLengthRule(1000);
        TieredDriverWindow item = TieredDriverWindows.newTieredDriverWindow("x", "y");
        item.setCountry("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCountry("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
