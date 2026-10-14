package com.acme.finance.revrec.schedule.schedulenotice;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SchedulePolicyRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        SchedulePolicyRequiredCodeRule rule = new SchedulePolicyRequiredCodeRule("schedule policy needs this field");
        SchedulePolicy item = SchedulePolicies.newSchedulePolicy("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
