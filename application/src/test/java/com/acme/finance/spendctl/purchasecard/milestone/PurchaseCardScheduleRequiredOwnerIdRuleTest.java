package com.acme.finance.spendctl.purchasecard.milestone;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PurchaseCardScheduleRequiredOwnerIdRuleTest {
    @Test
    void flagsABlankOwnerId() {
        PurchaseCardScheduleRequiredOwnerIdRule rule = new PurchaseCardScheduleRequiredOwnerIdRule("purchase card schedule needs this field");
        PurchaseCardSchedule item = PurchaseCardSchedules.newPurchaseCardSchedule("", "");
        item.setOwnerId("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
