package com.acme.finance.spendctl.vendorspend.recorditem;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RollingVendorSpendBaselineCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        RollingVendorSpendBaselineCodeLengthRule rule = new RollingVendorSpendBaselineCodeLengthRule(255);
        RollingVendorSpendBaseline item = RollingVendorSpendBaselines.newRollingVendorSpendBaseline("x", "y");
        item.setCode("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
