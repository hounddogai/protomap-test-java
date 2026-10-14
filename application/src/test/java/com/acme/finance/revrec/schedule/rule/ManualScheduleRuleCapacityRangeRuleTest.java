package com.acme.finance.revrec.schedule.rule;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ManualScheduleRuleCapacityRangeRuleTest {
    @Test
    void flagsValuesAboveCapacity() {
        ManualScheduleRuleCapacityRangeRule rule = new ManualScheduleRuleCapacityRangeRule(32, 1000);
        ManualScheduleRule item = ManualScheduleRules.newManualScheduleRule("x", "y");
        item.setCapacity(1001);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
