package com.acme.finance.spendctl.vendorspend.schedule;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class VendorSpendScheduleCeilingRangeRuleTest {
    @Test
    void flagsValuesAboveCeiling() {
        VendorSpendScheduleCeilingRangeRule rule = new VendorSpendScheduleCeilingRangeRule(4.7, 4998.1);
        VendorSpendSchedule item = VendorSpendSchedules.newVendorSpendSchedule("x", "y");
        item.setCeiling(4999.6);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
