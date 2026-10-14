package com.acme.finance.taxops.provision.schedule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ProvisionScheduleCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        ProvisionScheduleCodeLengthRule rule = new ProvisionScheduleCodeLengthRule(80);
        ProvisionSchedule item = ProvisionSchedules.newProvisionSchedule("x", "y");
        item.setCode("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
