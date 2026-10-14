package com.acme.finance.spendctl.vendorspend.schedule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class VendorSpendScheduleDescriptionLengthRuleTest {
    @Test
    void flagsALongDescription() {
        VendorSpendScheduleDescriptionLengthRule rule = new VendorSpendScheduleDescriptionLengthRule(255);
        VendorSpendSchedule item = VendorSpendSchedules.newVendorSpendSchedule("x", "y");
        item.setDescription("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setDescription("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
