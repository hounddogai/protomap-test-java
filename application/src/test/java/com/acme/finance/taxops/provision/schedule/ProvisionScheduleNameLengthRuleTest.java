package com.acme.finance.taxops.provision.schedule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ProvisionScheduleNameLengthRuleTest {
    @Test
    void flagsALongName() {
        ProvisionScheduleNameLengthRule rule = new ProvisionScheduleNameLengthRule(80);
        ProvisionSchedule item = ProvisionSchedules.newProvisionSchedule("x", "y");
        item.setName("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setName("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
