package com.acme.finance.fpna.driver.summary;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class GlobalDriverExceptionCostRangeRuleTest {
    @Test
    void flagsValuesAboveCost() {
        GlobalDriverExceptionCostRangeRule rule = new GlobalDriverExceptionCostRangeRule(9.0, 3372.2);
        GlobalDriverException item = GlobalDriverExceptions.newGlobalDriverException("x", "y");
        item.setCost(3373.7);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
