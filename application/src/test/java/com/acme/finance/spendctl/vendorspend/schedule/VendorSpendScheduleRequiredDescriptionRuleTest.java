package com.acme.finance.spendctl.vendorspend.schedule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class VendorSpendScheduleRequiredDescriptionRuleTest {
    @Test
    void flagsABlankDescription() {
        VendorSpendScheduleRequiredDescriptionRule rule = new VendorSpendScheduleRequiredDescriptionRule("vendor spend schedule needs an entry");
        VendorSpendSchedule item = VendorSpendSchedules.newVendorSpendSchedule("", "");
        item.setDescription("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
