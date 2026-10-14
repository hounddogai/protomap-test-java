package com.acme.finance.revrec.standaloneprice.window;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class StandalonePriceScheduleMinimumRangeRuleTest {
    @Test
    void flagsValuesAboveMinimum() {
        StandalonePriceScheduleMinimumRangeRule rule = new StandalonePriceScheduleMinimumRangeRule(0.8, 597.4);
        StandalonePriceSchedule item = StandalonePriceSchedules.newStandalonePriceSchedule("x", "y");
        item.setMinimum(598.9);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
