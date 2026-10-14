package com.acme.finance.spendctl.purchasecard.snapshot;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class StrictPurchaseCardScheduleWeightRangeRuleTest {
    @Test
    void flagsValuesAboveWeight() {
        StrictPurchaseCardScheduleWeightRangeRule rule = new StrictPurchaseCardScheduleWeightRangeRule(3.8, 2374.0);
        StrictPurchaseCardSchedule item = StrictPurchaseCardSchedules.newStrictPurchaseCardSchedule("x", "y");
        item.setWeight(2375.5);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
