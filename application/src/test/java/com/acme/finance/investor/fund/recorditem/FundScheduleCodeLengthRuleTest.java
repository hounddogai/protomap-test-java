package com.acme.finance.investor.fund.recorditem;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FundScheduleCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        FundScheduleCodeLengthRule rule = new FundScheduleCodeLengthRule(3600);
        FundSchedule item = FundSchedules.newFundSchedule("x", "y");
        item.setCode("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
