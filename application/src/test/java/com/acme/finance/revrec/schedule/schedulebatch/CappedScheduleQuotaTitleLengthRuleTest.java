package com.acme.finance.revrec.schedule.schedulebatch;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CappedScheduleQuotaTitleLengthRuleTest {
    @Test
    void flagsALongTitle() {
        CappedScheduleQuotaTitleLengthRule rule = new CappedScheduleQuotaTitleLengthRule(80);
        CappedScheduleQuota item = CappedScheduleQuotas.newCappedScheduleQuota("x", "y");
        item.setTitle("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTitle("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
