package com.acme.finance.closeops.accrual.manifest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AccrualScheduleRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        AccrualScheduleRequiredTitleRule rule = new AccrualScheduleRequiredTitleRule("accrual schedule needs a value");
        AccrualSchedule item = AccrualSchedules.newAccrualSchedule("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
