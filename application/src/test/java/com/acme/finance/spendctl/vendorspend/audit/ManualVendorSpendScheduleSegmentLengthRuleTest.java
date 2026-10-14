package com.acme.finance.spendctl.vendorspend.audit;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ManualVendorSpendScheduleSegmentLengthRuleTest {
    @Test
    void flagsALongSegment() {
        ManualVendorSpendScheduleSegmentLengthRule rule = new ManualVendorSpendScheduleSegmentLengthRule(64);
        ManualVendorSpendSchedule item = ManualVendorSpendSchedules.newManualVendorSpendSchedule("x", "y");
        item.setSegment("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setSegment("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
