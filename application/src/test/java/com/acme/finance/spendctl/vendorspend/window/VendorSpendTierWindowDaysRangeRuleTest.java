package com.acme.finance.spendctl.vendorspend.window;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class VendorSpendTierWindowDaysRangeRuleTest {
    @Test
    void flagsValuesAboveWindowDays() {
        VendorSpendTierWindowDaysRangeRule rule = new VendorSpendTierWindowDaysRangeRule(16, 32);
        VendorSpendTier item = VendorSpendTiers.newVendorSpendTier("x", "y");
        item.setWindowDays(33);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
