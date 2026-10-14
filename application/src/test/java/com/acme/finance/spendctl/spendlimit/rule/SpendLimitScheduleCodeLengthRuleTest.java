package com.acme.finance.spendctl.spendlimit.rule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SpendLimitScheduleCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        SpendLimitScheduleCodeLengthRule rule = new SpendLimitScheduleCodeLengthRule(32);
        SpendLimitSchedule item = SpendLimitSchedules.newSpendLimitSchedule("x", "y");
        item.setCode("x".repeat(33));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
