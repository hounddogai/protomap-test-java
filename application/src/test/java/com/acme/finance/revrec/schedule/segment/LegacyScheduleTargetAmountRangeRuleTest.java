package com.acme.finance.revrec.schedule.segment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LegacyScheduleTargetAmountRangeRuleTest {
    @Test
    void flagsValuesAboveAmount() {
        LegacyScheduleTargetAmountRangeRule rule = new LegacyScheduleTargetAmountRangeRule(3.7, 3518.1);
        LegacyScheduleTarget item = LegacyScheduleTargets.newLegacyScheduleTarget("x", "y");
        item.setAmount(3519.6);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
