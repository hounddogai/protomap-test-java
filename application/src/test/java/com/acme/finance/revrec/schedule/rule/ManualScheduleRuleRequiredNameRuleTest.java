package com.acme.finance.revrec.schedule.rule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ManualScheduleRuleRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        ManualScheduleRuleRequiredNameRule rule = new ManualScheduleRuleRequiredNameRule("manual schedule rule needs a value");
        ManualScheduleRule item = ManualScheduleRules.newManualScheduleRule("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
