package com.acme.finance.investor.nav.draft;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ScheduledNavAdjustmentCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        ScheduledNavAdjustmentCodeLengthRule rule = new ScheduledNavAdjustmentCodeLengthRule(86400);
        ScheduledNavAdjustment item = ScheduledNavAdjustments.newScheduledNavAdjustment("x", "y");
        item.setCode("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
