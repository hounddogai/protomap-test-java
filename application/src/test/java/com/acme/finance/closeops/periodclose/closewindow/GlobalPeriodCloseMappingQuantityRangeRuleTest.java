package com.acme.finance.closeops.periodclose.closewindow;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class GlobalPeriodCloseMappingQuantityRangeRuleTest {
    @Test
    void flagsValuesAboveQuantity() {
        GlobalPeriodCloseMappingQuantityRangeRule rule = new GlobalPeriodCloseMappingQuantityRangeRule(80, 3600);
        GlobalPeriodCloseMapping item = GlobalPeriodCloseMappings.newGlobalPeriodCloseMapping("x", "y");
        item.setQuantity(3601);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
