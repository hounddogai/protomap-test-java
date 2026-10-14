package com.acme.finance.leasing.renewal.schedule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RenewalScheduleInvoiceRefLengthRuleTest {
    @Test
    void flagsALongInvoiceRef() {
        RenewalScheduleInvoiceRefLengthRule rule = new RenewalScheduleInvoiceRefLengthRule(32);
        RenewalSchedule item = RenewalSchedules.newRenewalSchedule("x", "y");
        item.setInvoiceRef("x".repeat(33));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setInvoiceRef("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
