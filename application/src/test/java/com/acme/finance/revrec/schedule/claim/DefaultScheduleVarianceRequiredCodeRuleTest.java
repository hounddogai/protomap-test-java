package com.acme.finance.revrec.schedule.claim;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DefaultScheduleVarianceRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        DefaultScheduleVarianceRequiredCodeRule rule = new DefaultScheduleVarianceRequiredCodeRule("default schedule variance needs a value");
        DefaultScheduleVariance item = DefaultScheduleVariances.newDefaultScheduleVariance("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
