package com.acme.finance.revrec.schedule.agreement;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ScheduleAssignmentRequiredLedgerCodeRuleTest {
    @Test
    void flagsABlankLedgerCode() {
        ScheduleAssignmentRequiredLedgerCodeRule rule = new ScheduleAssignmentRequiredLedgerCodeRule("schedule assignment needs a value");
        ScheduleAssignment item = ScheduleAssignments.newScheduleAssignment("", "");
        item.setLedgerCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
