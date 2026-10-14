package com.acme.finance.taxops.provision.schedule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ProvisionScheduleCountryLengthRuleTest {
    @Test
    void flagsALongCountry() {
        ProvisionScheduleCountryLengthRule rule = new ProvisionScheduleCountryLengthRule(80);
        ProvisionSchedule item = ProvisionSchedules.newProvisionSchedule("x", "y");
        item.setCountry("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCountry("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
