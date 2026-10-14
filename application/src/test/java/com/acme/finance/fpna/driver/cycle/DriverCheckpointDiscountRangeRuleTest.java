package com.acme.finance.fpna.driver.cycle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class DriverCheckpointDiscountRangeRuleTest {
    @Test
    void flagsValuesAboveDiscount() {
        DriverCheckpointDiscountRangeRule rule = new DriverCheckpointDiscountRangeRule(6.7, 2623.6);
        DriverCheckpoint item = DriverCheckpoints.newDriverCheckpoint("x", "y");
        item.setDiscount(2625.1);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
