package com.acme.finance.revrec.schedule.slot;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ScheduleRuleStartsAtRangeRuleTest {
    @Test
    void flagsValuesAboveStartsAt() {
        ScheduleRuleStartsAtRangeRule rule = new ScheduleRuleStartsAtRangeRule(64, 80);
        ScheduleRule item = ScheduleRules.newScheduleRule("x", "y");
        item.setStartsAt(81);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
