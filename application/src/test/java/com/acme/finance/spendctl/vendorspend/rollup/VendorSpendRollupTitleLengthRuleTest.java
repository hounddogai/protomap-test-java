package com.acme.finance.spendctl.vendorspend.rollup;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class VendorSpendRollupTitleLengthRuleTest {
    @Test
    void flagsALongTitle() {
        VendorSpendRollupTitleLengthRule rule = new VendorSpendRollupTitleLengthRule(1000);
        VendorSpendRollup item = VendorSpendRollups.newVendorSpendRollup("x", "y");
        item.setTitle("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTitle("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
