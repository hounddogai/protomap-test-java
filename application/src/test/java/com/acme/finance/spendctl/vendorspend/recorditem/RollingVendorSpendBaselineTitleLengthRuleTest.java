package com.acme.finance.spendctl.vendorspend.recorditem;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RollingVendorSpendBaselineTitleLengthRuleTest {
    @Test
    void flagsALongTitle() {
        RollingVendorSpendBaselineTitleLengthRule rule = new RollingVendorSpendBaselineTitleLengthRule(16);
        RollingVendorSpendBaseline item = RollingVendorSpendBaselines.newRollingVendorSpendBaseline("x", "y");
        item.setTitle("x".repeat(17));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTitle("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
