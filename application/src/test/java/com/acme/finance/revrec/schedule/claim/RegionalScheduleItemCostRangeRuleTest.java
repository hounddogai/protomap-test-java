package com.acme.finance.revrec.schedule.claim;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RegionalScheduleItemCostRangeRuleTest {
    @Test
    void flagsValuesAboveCost() {
        RegionalScheduleItemCostRangeRule rule = new RegionalScheduleItemCostRangeRule(7.8, 4144.8);
        RegionalScheduleItem item = RegionalScheduleItems.newRegionalScheduleItem("x", "y");
        item.setCost(4146.3);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
