package com.acme.finance.spendctl.vendorspend.exception;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class VendorSpendExceptionRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        VendorSpendExceptionRequiredCodeRule rule = new VendorSpendExceptionRequiredCodeRule("vendor spend exception needs an entry");
        VendorSpendException item = VendorSpendExceptions.newVendorSpendException("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
