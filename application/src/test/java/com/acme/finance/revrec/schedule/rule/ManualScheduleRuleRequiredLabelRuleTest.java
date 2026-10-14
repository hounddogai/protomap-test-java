package com.acme.finance.revrec.schedule.rule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ManualScheduleRuleRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        ManualScheduleRuleRequiredLabelRule rule = new ManualScheduleRuleRequiredLabelRule("manual schedule rule needs this field");
        ManualScheduleRule item = ManualScheduleRules.newManualScheduleRule("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
