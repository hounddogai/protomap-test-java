package com.acme.finance.revrec.schedule.schedulebatch;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CappedScheduleQuotaCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        CappedScheduleQuotaCodeLengthRule rule = new CappedScheduleQuotaCodeLengthRule(86400);
        CappedScheduleQuota item = CappedScheduleQuotas.newCappedScheduleQuota("x", "y");
        item.setCode("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
