package com.acme.finance.spendctl.vendorspend.plan;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LenientVendorSpendBaselineRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        LenientVendorSpendBaselineRequiredLabelRule rule = new LenientVendorSpendBaselineRequiredLabelRule("lenient vendor spend baseline needs a value");
        LenientVendorSpendBaseline item = LenientVendorSpendBaselines.newLenientVendorSpendBaseline("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
