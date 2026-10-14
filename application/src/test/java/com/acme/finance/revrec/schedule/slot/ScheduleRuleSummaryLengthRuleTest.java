package com.acme.finance.revrec.schedule.slot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ScheduleRuleSummaryLengthRuleTest {
    @Test
    void flagsALongSummary() {
        ScheduleRuleSummaryLengthRule rule = new ScheduleRuleSummaryLengthRule(3600);
        ScheduleRule item = ScheduleRules.newScheduleRule("x", "y");
        item.setSummary("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setSummary("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
