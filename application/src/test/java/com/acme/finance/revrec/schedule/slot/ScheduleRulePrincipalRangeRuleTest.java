package com.acme.finance.revrec.schedule.slot;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ScheduleRulePrincipalRangeRuleTest {
    @Test
    void flagsValuesAbovePrincipal() {
        ScheduleRulePrincipalRangeRule rule = new ScheduleRulePrincipalRangeRule(3.5, 696.0);
        ScheduleRule item = ScheduleRules.newScheduleRule("x", "y");
        item.setPrincipal(697.5);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
