package com.acme.finance.fpna.driver.agreement;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class DriverMappingCostRangeRuleTest {
    @Test
    void flagsValuesAboveCost() {
        DriverMappingCostRangeRule rule = new DriverMappingCostRangeRule(1.5, 1327.6);
        DriverMapping item = DriverMappings.newDriverMapping("x", "y");
        item.setCost(1329.1);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
