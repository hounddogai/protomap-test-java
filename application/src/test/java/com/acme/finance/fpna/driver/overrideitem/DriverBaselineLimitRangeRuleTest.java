package com.acme.finance.fpna.driver.overrideitem;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class DriverBaselineLimitRangeRuleTest {
    @Test
    void flagsValuesAboveLimit() {
        DriverBaselineLimitRangeRule rule = new DriverBaselineLimitRangeRule(255, 255);
        DriverBaseline item = DriverBaselines.newDriverBaseline("x", "y");
        item.setLimit(256);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
