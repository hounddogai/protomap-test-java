package com.acme.finance.spendctl.vendorspend.rollup;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class VendorSpendOverrideWeightRangeRuleTest {
    @Test
    void flagsValuesAboveWeight() {
        VendorSpendOverrideWeightRangeRule rule = new VendorSpendOverrideWeightRangeRule(3.7, 3111.8);
        VendorSpendOverride item = VendorSpendOverrides.newVendorSpendOverride("x", "y");
        item.setWeight(3113.3);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
