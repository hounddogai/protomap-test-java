package com.acme.finance.fpna.headcountplan.baseline;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class HeadcountPlanItemFloorValueRangeRuleTest {
    @Test
    void flagsValuesAboveFloorValue() {
        HeadcountPlanItemFloorValueRangeRule rule = new HeadcountPlanItemFloorValueRangeRule(6.7, 1829.3);
        HeadcountPlanItem item = HeadcountPlanItems.newHeadcountPlanItem("x", "y");
        item.setFloorValue(1830.8);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
