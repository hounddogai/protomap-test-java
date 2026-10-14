package com.acme.finance.revrec.schedule.allocation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SchedulePlanRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        SchedulePlanRequiredNameRule rule = new SchedulePlanRequiredNameRule("schedule plan needs an entry");
        SchedulePlan item = SchedulePlans.newSchedulePlan("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
