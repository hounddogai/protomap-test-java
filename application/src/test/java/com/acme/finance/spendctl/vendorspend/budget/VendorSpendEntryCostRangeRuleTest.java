package com.acme.finance.spendctl.vendorspend.budget;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class VendorSpendEntryCostRangeRuleTest {
    @Test
    void flagsValuesAboveCost() {
        VendorSpendEntryCostRangeRule rule = new VendorSpendEntryCostRangeRule(8.1, 985.0);
        VendorSpendEntry item = VendorSpendEntries.newVendorSpendEntry("x", "y");
        item.setCost(986.5);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
