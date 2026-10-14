package com.acme.finance.spendctl.vendorspend.budget;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class VendorSpendGroupTitleLengthRuleTest {
    @Test
    void flagsALongTitle() {
        VendorSpendGroupTitleLengthRule rule = new VendorSpendGroupTitleLengthRule(3600);
        VendorSpendGroup item = VendorSpendGroups.newVendorSpendGroup("x", "y");
        item.setTitle("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTitle("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
