package com.acme.finance.spendctl.vendorspend.schedule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class VendorSpendScheduleRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        VendorSpendScheduleRequiredCodeRule rule = new VendorSpendScheduleRequiredCodeRule("vendor spend schedule needs a value");
        VendorSpendSchedule item = VendorSpendSchedules.newVendorSpendSchedule("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
