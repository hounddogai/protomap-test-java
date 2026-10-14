package com.acme.finance.spendctl.vendorspend.budget;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class VendorSpendEntryRevisionRangeRuleTest {
    @Test
    void flagsValuesAboveRevision() {
        VendorSpendEntryRevisionRangeRule rule = new VendorSpendEntryRevisionRangeRule(32, 64);
        VendorSpendEntry item = VendorSpendEntries.newVendorSpendEntry("x", "y");
        item.setRevision(65);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
