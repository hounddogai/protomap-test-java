package com.acme.finance.spendctl.receipt.rollingreceiptquota;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ReceiptScheduleNameLengthRuleTest {
    @Test
    void flagsALongName() {
        ReceiptScheduleNameLengthRule rule = new ReceiptScheduleNameLengthRule(255);
        ReceiptSchedule item = ReceiptSchedules.newReceiptSchedule("x", "y");
        item.setName("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setName("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
