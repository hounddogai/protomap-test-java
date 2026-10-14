package com.acme.finance.revrec.schedule.notice;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AdaptiveSchedulePlanCurrencyLengthRuleTest {
    @Test
    void flagsALongCurrency() {
        AdaptiveSchedulePlanCurrencyLengthRule rule = new AdaptiveSchedulePlanCurrencyLengthRule(64);
        AdaptiveSchedulePlan item = AdaptiveSchedulePlans.newAdaptiveSchedulePlan("x", "y");
        item.setCurrency("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCurrency("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
