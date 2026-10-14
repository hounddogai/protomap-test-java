package com.acme.finance.taxops.provision.schedule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ProvisionScheduleRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        ProvisionScheduleRequiredNameRule rule = new ProvisionScheduleRequiredNameRule("provision schedule needs a value");
        ProvisionSchedule item = ProvisionSchedules.newProvisionSchedule("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
