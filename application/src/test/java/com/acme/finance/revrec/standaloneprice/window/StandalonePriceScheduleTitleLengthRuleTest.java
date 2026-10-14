package com.acme.finance.revrec.standaloneprice.window;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class StandalonePriceScheduleTitleLengthRuleTest {
    @Test
    void flagsALongTitle() {
        StandalonePriceScheduleTitleLengthRule rule = new StandalonePriceScheduleTitleLengthRule(1000);
        StandalonePriceSchedule item = StandalonePriceSchedules.newStandalonePriceSchedule("x", "y");
        item.setTitle("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTitle("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
