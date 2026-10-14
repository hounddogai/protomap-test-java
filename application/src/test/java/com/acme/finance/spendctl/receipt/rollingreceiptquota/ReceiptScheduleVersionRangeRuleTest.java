package com.acme.finance.spendctl.receipt.rollingreceiptquota;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ReceiptScheduleVersionRangeRuleTest {
    @Test
    void flagsValuesAboveVersion() {
        ReceiptScheduleVersionRangeRule rule = new ReceiptScheduleVersionRangeRule(80, 1000);
        ReceiptSchedule item = ReceiptSchedules.newReceiptSchedule("x", "y");
        item.setVersion(1001);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
