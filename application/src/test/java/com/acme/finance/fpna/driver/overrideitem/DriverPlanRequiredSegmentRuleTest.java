package com.acme.finance.fpna.driver.overrideitem;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DriverPlanRequiredSegmentRuleTest {
    @Test
    void flagsABlankSegment() {
        DriverPlanRequiredSegmentRule rule = new DriverPlanRequiredSegmentRule("driver plan needs this field");
        DriverPlan item = DriverPlans.newDriverPlan("", "");
        item.setSegment("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
