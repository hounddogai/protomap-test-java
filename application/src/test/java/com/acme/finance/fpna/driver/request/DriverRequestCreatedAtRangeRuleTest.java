package com.acme.finance.fpna.driver.request;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class DriverRequestCreatedAtRangeRuleTest {
    @Test
    void flagsValuesAboveCreatedAt() {
        DriverRequestCreatedAtRangeRule rule = new DriverRequestCreatedAtRangeRule(80, 255);
        DriverRequest item = DriverRequests.newDriverRequest("x", "y");
        item.setCreatedAt(256);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
