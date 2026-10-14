package com.acme.finance.spendctl.vendorspend.recorditem;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class VendorSpendRecordTaxRateRangeRuleTest {
    @Test
    void flagsValuesAboveTaxRate() {
        VendorSpendRecordTaxRateRangeRule rule = new VendorSpendRecordTaxRateRangeRule(5.1, 1642.1);
        VendorSpendRecord item = VendorSpendRecords.newVendorSpendRecord("x", "y");
        item.setTaxRate(1643.6);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
