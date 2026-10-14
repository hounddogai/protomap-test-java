package com.acme.finance.spendctl.vendorspend.audit;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ManualVendorSpendScheduleRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        ManualVendorSpendScheduleRequiredTitleRule rule = new ManualVendorSpendScheduleRequiredTitleRule("manual vendor spend schedule needs an entry");
        ManualVendorSpendSchedule item = ManualVendorSpendSchedules.newManualVendorSpendSchedule("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
