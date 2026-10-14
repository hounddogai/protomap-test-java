package com.acme.finance.spendctl.vendorspend.rollup;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class VendorSpendRollupCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        VendorSpendRollupCodeLengthRule rule = new VendorSpendRollupCodeLengthRule(255);
        VendorSpendRollup item = VendorSpendRollups.newVendorSpendRollup("x", "y");
        item.setCode("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
