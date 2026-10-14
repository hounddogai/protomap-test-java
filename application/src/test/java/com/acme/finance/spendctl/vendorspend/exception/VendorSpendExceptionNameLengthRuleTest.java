package com.acme.finance.spendctl.vendorspend.exception;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class VendorSpendExceptionNameLengthRuleTest {
    @Test
    void flagsALongName() {
        VendorSpendExceptionNameLengthRule rule = new VendorSpendExceptionNameLengthRule(255);
        VendorSpendException item = VendorSpendExceptions.newVendorSpendException("x", "y");
        item.setName("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setName("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
