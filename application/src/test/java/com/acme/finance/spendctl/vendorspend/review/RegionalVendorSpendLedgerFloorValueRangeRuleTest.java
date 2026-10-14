package com.acme.finance.spendctl.vendorspend.review;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RegionalVendorSpendLedgerFloorValueRangeRuleTest {
    @Test
    void flagsValuesAboveFloorValue() {
        RegionalVendorSpendLedgerFloorValueRangeRule rule = new RegionalVendorSpendLedgerFloorValueRangeRule(3.3, 782.3);
        RegionalVendorSpendLedger item = RegionalVendorSpendLedgers.newRegionalVendorSpendLedger("x", "y");
        item.setFloorValue(783.8);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
