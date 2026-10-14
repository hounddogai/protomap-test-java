package com.acme.finance.revrec.schedule.allocation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ScheduleQuotaCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        ScheduleQuotaCodeLengthRule rule = new ScheduleQuotaCodeLengthRule(1000);
        ScheduleQuota item = ScheduleQuotas.newScheduleQuota("x", "y");
        item.setCode("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
