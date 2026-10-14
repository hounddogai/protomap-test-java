package com.acme.finance.spendctl.vendorspend.adjustment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class VendorSpendAdjustmentPriorityRangeRuleTest {
    @Test
    void flagsValuesAbovePriority() {
        VendorSpendAdjustmentPriorityRangeRule rule = new VendorSpendAdjustmentPriorityRangeRule(80, 86400);
        VendorSpendAdjustment item = VendorSpendAdjustments.newVendorSpendAdjustment("x", "y");
        item.setPriority(86401);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
