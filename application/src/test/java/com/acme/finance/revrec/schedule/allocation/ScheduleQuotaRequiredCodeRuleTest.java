package com.acme.finance.revrec.schedule.allocation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ScheduleQuotaRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        ScheduleQuotaRequiredCodeRule rule = new ScheduleQuotaRequiredCodeRule("schedule quota needs an entry");
        ScheduleQuota item = ScheduleQuotas.newScheduleQuota("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
