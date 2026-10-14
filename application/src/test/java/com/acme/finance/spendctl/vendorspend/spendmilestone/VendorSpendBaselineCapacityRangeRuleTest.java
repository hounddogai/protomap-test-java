package com.acme.finance.spendctl.vendorspend.spendmilestone;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class VendorSpendBaselineCapacityRangeRuleTest {
    @Test
    void flagsValuesAboveCapacity() {
        VendorSpendBaselineCapacityRangeRule rule = new VendorSpendBaselineCapacityRangeRule(80, 86400);
        VendorSpendBaseline item = VendorSpendBaselines.newVendorSpendBaseline("x", "y");
        item.setCapacity(86401);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
