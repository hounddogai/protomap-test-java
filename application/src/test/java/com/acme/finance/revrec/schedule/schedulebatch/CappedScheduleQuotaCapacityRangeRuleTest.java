package com.acme.finance.revrec.schedule.schedulebatch;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CappedScheduleQuotaCapacityRangeRuleTest {
    @Test
    void flagsValuesAboveCapacity() {
        CappedScheduleQuotaCapacityRangeRule rule = new CappedScheduleQuotaCapacityRangeRule(16, 120);
        CappedScheduleQuota item = CappedScheduleQuotas.newCappedScheduleQuota("x", "y");
        item.setCapacity(121);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
