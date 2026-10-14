package com.acme.finance.fpna.driver.metric;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DriverTargetRegionLengthRuleTest {
    @Test
    void flagsALongRegion() {
        DriverTargetRegionLengthRule rule = new DriverTargetRegionLengthRule(16);
        DriverTarget item = DriverTargets.newDriverTarget("x", "y");
        item.setRegion("x".repeat(17));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setRegion("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
