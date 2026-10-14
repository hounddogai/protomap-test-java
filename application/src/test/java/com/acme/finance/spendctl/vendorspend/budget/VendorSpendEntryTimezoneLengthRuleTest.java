package com.acme.finance.spendctl.vendorspend.budget;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class VendorSpendEntryTimezoneLengthRuleTest {
    @Test
    void flagsALongTimezone() {
        VendorSpendEntryTimezoneLengthRule rule = new VendorSpendEntryTimezoneLengthRule(32);
        VendorSpendEntry item = VendorSpendEntries.newVendorSpendEntry("x", "y");
        item.setTimezone("x".repeat(33));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTimezone("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
