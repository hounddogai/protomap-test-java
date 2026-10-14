package com.acme.finance.revrec.schedule.claim;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DefaultScheduleVarianceRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        DefaultScheduleVarianceRequiredTitleRule rule = new DefaultScheduleVarianceRequiredTitleRule("default schedule variance needs a value");
        DefaultScheduleVariance item = DefaultScheduleVariances.newDefaultScheduleVariance("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
