package com.acme.finance.spendctl.vendorspend.window;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class VendorSpendTierNameLengthRuleTest {
    @Test
    void flagsALongName() {
        VendorSpendTierNameLengthRule rule = new VendorSpendTierNameLengthRule(80);
        VendorSpendTier item = VendorSpendTiers.newVendorSpendTier("x", "y");
        item.setName("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setName("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
