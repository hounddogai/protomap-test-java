package com.acme.finance.spendctl.vendorspend.rollup;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class VendorSpendRollupWindowDaysRangeRuleTest {
    @Test
    void flagsValuesAboveWindowDays() {
        VendorSpendRollupWindowDaysRangeRule rule = new VendorSpendRollupWindowDaysRangeRule(80, 86400);
        VendorSpendRollup item = VendorSpendRollups.newVendorSpendRollup("x", "y");
        item.setWindowDays(86401);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
