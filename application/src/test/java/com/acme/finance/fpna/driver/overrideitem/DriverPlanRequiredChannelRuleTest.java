package com.acme.finance.fpna.driver.overrideitem;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DriverPlanRequiredChannelRuleTest {
    @Test
    void flagsABlankChannel() {
        DriverPlanRequiredChannelRule rule = new DriverPlanRequiredChannelRule("driver plan needs this field");
        DriverPlan item = DriverPlans.newDriverPlan("", "");
        item.setChannel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
