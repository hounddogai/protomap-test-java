package com.acme.finance.spendctl.vendorspend.plan;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LenientVendorSpendBaselineLabelLengthRuleTest {
    @Test
    void flagsALongLabel() {
        LenientVendorSpendBaselineLabelLengthRule rule = new LenientVendorSpendBaselineLabelLengthRule(255);
        LenientVendorSpendBaseline item = LenientVendorSpendBaselines.newLenientVendorSpendBaseline("x", "y");
        item.setLabel("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLabel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
