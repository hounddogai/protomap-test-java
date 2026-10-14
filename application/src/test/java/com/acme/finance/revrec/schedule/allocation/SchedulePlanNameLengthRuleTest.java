package com.acme.finance.revrec.schedule.allocation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SchedulePlanNameLengthRuleTest {
    @Test
    void flagsALongName() {
        SchedulePlanNameLengthRule rule = new SchedulePlanNameLengthRule(64);
        SchedulePlan item = SchedulePlans.newSchedulePlan("x", "y");
        item.setName("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setName("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
