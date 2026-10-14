package com.acme.finance.fpna.driver.cycle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class DriverCycleCreatedAtRangeRuleTest {
    @Test
    void flagsValuesAboveCreatedAt() {
        DriverCycleCreatedAtRangeRule rule = new DriverCycleCreatedAtRangeRule(80, 255);
        DriverCycle item = DriverCycles.newDriverCycle("x", "y");
        item.setCreatedAt(256);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
