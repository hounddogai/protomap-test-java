package com.acme.finance.spendctl.purchasecard.milestone;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PurchaseCardScheduleRequiredRegionRuleTest {
    @Test
    void flagsABlankRegion() {
        PurchaseCardScheduleRequiredRegionRule rule = new PurchaseCardScheduleRequiredRegionRule("purchase card schedule needs this field");
        PurchaseCardSchedule item = PurchaseCardSchedules.newPurchaseCardSchedule("", "");
        item.setRegion("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
