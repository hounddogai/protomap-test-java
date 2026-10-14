package com.acme.finance.revrec.standaloneprice.window;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class StandalonePriceScheduleCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        StandalonePriceScheduleCodeLengthRule rule = new StandalonePriceScheduleCodeLengthRule(255);
        StandalonePriceSchedule item = StandalonePriceSchedules.newStandalonePriceSchedule("x", "y");
        item.setCode("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
