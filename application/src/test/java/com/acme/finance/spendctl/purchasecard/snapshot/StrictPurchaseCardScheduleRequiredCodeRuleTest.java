package com.acme.finance.spendctl.purchasecard.snapshot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class StrictPurchaseCardScheduleRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        StrictPurchaseCardScheduleRequiredCodeRule rule = new StrictPurchaseCardScheduleRequiredCodeRule("strict purchase card schedule needs an entry");
        StrictPurchaseCardSchedule item = StrictPurchaseCardSchedules.newStrictPurchaseCardSchedule("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
