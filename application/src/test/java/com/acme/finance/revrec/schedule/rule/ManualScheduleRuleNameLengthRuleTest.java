package com.acme.finance.revrec.schedule.rule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ManualScheduleRuleNameLengthRuleTest {
    @Test
    void flagsALongName() {
        ManualScheduleRuleNameLengthRule rule = new ManualScheduleRuleNameLengthRule(120);
        ManualScheduleRule item = ManualScheduleRules.newManualScheduleRule("x", "y");
        item.setName("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setName("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
