package com.acme.finance.spendctl.vendorspend.budget;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class VendorSpendGroupCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        VendorSpendGroupCodeLengthRule rule = new VendorSpendGroupCodeLengthRule(16);
        VendorSpendGroup item = VendorSpendGroups.newVendorSpendGroup("x", "y");
        item.setCode("x".repeat(17));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
