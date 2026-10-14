package com.acme.finance.spendctl.vendorspend.spendvariance;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class VendorSpendRuleNameLengthRuleTest {
    @Test
    void flagsALongName() {
        VendorSpendRuleNameLengthRule rule = new VendorSpendRuleNameLengthRule(16);
        VendorSpendRule item = VendorSpendRules.newVendorSpendRule("x", "y");
        item.setName("x".repeat(17));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setName("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
