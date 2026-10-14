package com.acme.finance.revrec.schedule.allocation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ScheduleQuotaNameLengthRuleTest {
    @Test
    void flagsALongName() {
        ScheduleQuotaNameLengthRule rule = new ScheduleQuotaNameLengthRule(32);
        ScheduleQuota item = ScheduleQuotas.newScheduleQuota("x", "y");
        item.setName("x".repeat(33));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setName("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
