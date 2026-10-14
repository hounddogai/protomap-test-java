package com.acme.finance.spendctl.vendorspend.audit;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ManualVendorSpendScheduleRequiredSegmentRuleTest {
    @Test
    void flagsABlankSegment() {
        ManualVendorSpendScheduleRequiredSegmentRule rule = new ManualVendorSpendScheduleRequiredSegmentRule("manual vendor spend schedule needs an entry");
        ManualVendorSpendSchedule item = ManualVendorSpendSchedules.newManualVendorSpendSchedule("", "");
        item.setSegment("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
