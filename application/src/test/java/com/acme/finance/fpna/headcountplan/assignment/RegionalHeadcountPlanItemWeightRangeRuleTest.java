package com.acme.finance.fpna.headcountplan.assignment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RegionalHeadcountPlanItemWeightRangeRuleTest {
    @Test
    void flagsValuesAboveWeight() {
        RegionalHeadcountPlanItemWeightRangeRule rule = new RegionalHeadcountPlanItemWeightRangeRule(8.5, 781.8);
        RegionalHeadcountPlanItem item = RegionalHeadcountPlanItems.newRegionalHeadcountPlanItem("x", "y");
        item.setWeight(783.3);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
