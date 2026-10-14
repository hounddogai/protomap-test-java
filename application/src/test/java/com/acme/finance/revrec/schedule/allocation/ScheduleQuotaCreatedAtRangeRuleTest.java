package com.acme.finance.revrec.schedule.allocation;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ScheduleQuotaCreatedAtRangeRuleTest {
    @Test
    void flagsValuesAboveCreatedAt() {
        ScheduleQuotaCreatedAtRangeRule rule = new ScheduleQuotaCreatedAtRangeRule(64, 3600);
        ScheduleQuota item = ScheduleQuotas.newScheduleQuota("x", "y");
        item.setCreatedAt(3601);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
