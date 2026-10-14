package com.acme.finance.spendctl.vendorspend.rollup;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class VendorSpendOverrideFloorValueRangeRuleTest {
    @Test
    void flagsValuesAboveFloorValue() {
        VendorSpendOverrideFloorValueRangeRule rule = new VendorSpendOverrideFloorValueRangeRule(6.3, 3790.7);
        VendorSpendOverride item = VendorSpendOverrides.newVendorSpendOverride("x", "y");
        item.setFloorValue(3792.2);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
