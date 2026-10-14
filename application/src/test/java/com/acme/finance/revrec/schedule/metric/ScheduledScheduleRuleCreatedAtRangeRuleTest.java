package com.acme.finance.revrec.schedule.metric;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ScheduledScheduleRuleCreatedAtRangeRuleTest {
    @Test
    void flagsValuesAboveCreatedAt() {
        ScheduledScheduleRuleCreatedAtRangeRule rule = new ScheduledScheduleRuleCreatedAtRangeRule(64, 255);
        ScheduledScheduleRule item = ScheduledScheduleRules.newScheduledScheduleRule("x", "y");
        item.setCreatedAt(256);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
