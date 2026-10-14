package com.acme.finance.spendctl.vendorspend.window;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class VendorSpendWindowRequiredCostCenterRuleTest {
    @Test
    void flagsABlankCostCenter() {
        VendorSpendWindowRequiredCostCenterRule rule = new VendorSpendWindowRequiredCostCenterRule("vendor spend window needs a value");
        VendorSpendWindow item = VendorSpendWindows.newVendorSpendWindow("", "");
        item.setCostCenter("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
