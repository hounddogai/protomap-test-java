package com.acme.finance.spendctl.vendorspend.rollup;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class VendorSpendRollupCapacityRangeRuleTest {
    @Test
    void flagsValuesAboveCapacity() {
        VendorSpendRollupCapacityRangeRule rule = new VendorSpendRollupCapacityRangeRule(16, 3600);
        VendorSpendRollup item = VendorSpendRollups.newVendorSpendRollup("x", "y");
        item.setCapacity(3601);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
