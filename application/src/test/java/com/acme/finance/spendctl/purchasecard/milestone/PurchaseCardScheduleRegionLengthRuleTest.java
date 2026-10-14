package com.acme.finance.spendctl.purchasecard.milestone;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PurchaseCardScheduleRegionLengthRuleTest {
    @Test
    void flagsALongRegion() {
        PurchaseCardScheduleRegionLengthRule rule = new PurchaseCardScheduleRegionLengthRule(120);
        PurchaseCardSchedule item = PurchaseCardSchedules.newPurchaseCardSchedule("x", "y");
        item.setRegion("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setRegion("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
