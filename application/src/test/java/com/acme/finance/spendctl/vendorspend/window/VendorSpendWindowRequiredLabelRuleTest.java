package com.acme.finance.spendctl.vendorspend.window;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class VendorSpendWindowRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        VendorSpendWindowRequiredLabelRule rule = new VendorSpendWindowRequiredLabelRule("vendor spend window needs an entry");
        VendorSpendWindow item = VendorSpendWindows.newVendorSpendWindow("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
