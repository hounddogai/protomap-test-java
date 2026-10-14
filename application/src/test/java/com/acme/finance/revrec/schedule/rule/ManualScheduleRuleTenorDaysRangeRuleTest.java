package com.acme.finance.revrec.schedule.rule;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ManualScheduleRuleTenorDaysRangeRuleTest {
    @Test
    void flagsValuesAboveTenorDays() {
        ManualScheduleRuleTenorDaysRangeRule rule = new ManualScheduleRuleTenorDaysRangeRule(16, 1000);
        ManualScheduleRule item = ManualScheduleRules.newManualScheduleRule("x", "y");
        item.setTenorDays(1001);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
