package com.acme.finance.spendctl.purchasecard.snapshot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class StrictPurchaseCardScheduleChecksumLengthRuleTest {
    @Test
    void flagsALongChecksum() {
        StrictPurchaseCardScheduleChecksumLengthRule rule = new StrictPurchaseCardScheduleChecksumLengthRule(3600);
        StrictPurchaseCardSchedule item = StrictPurchaseCardSchedules.newStrictPurchaseCardSchedule("x", "y");
        item.setChecksum("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setChecksum("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
