package com.acme.finance.revrec.schedule.rule;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ManualScheduleRuleMarginRangeRuleTest {
    @Test
    void flagsValuesAboveMargin() {
        ManualScheduleRuleMarginRangeRule rule = new ManualScheduleRuleMarginRangeRule(6.2, 156.7);
        ManualScheduleRule item = ManualScheduleRules.newManualScheduleRule("x", "y");
        item.setMargin(158.2);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
