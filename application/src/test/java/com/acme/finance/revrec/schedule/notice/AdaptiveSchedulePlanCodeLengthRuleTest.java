package com.acme.finance.revrec.schedule.notice;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AdaptiveSchedulePlanCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        AdaptiveSchedulePlanCodeLengthRule rule = new AdaptiveSchedulePlanCodeLengthRule(86400);
        AdaptiveSchedulePlan item = AdaptiveSchedulePlans.newAdaptiveSchedulePlan("x", "y");
        item.setCode("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
