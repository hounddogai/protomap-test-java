package com.acme.finance.revrec.schedule.metric;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ScheduledScheduleRuleLedgerCodeLengthRuleTest {
    @Test
    void flagsALongLedgerCode() {
        ScheduledScheduleRuleLedgerCodeLengthRule rule = new ScheduledScheduleRuleLedgerCodeLengthRule(255);
        ScheduledScheduleRule item = ScheduledScheduleRules.newScheduledScheduleRule("x", "y");
        item.setLedgerCode("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLedgerCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
