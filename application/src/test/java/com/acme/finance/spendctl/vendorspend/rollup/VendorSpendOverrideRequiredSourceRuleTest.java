package com.acme.finance.spendctl.vendorspend.rollup;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class VendorSpendOverrideRequiredSourceRuleTest {
    @Test
    void flagsABlankSource() {
        VendorSpendOverrideRequiredSourceRule rule = new VendorSpendOverrideRequiredSourceRule("vendor spend override needs a value");
        VendorSpendOverride item = VendorSpendOverrides.newVendorSpendOverride("", "");
        item.setSource("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
