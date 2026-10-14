package com.acme.finance.spendctl.vendorspend.exception;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class VendorSpendExceptionRequiredCostCenterRuleTest {
    @Test
    void flagsABlankCostCenter() {
        VendorSpendExceptionRequiredCostCenterRule rule = new VendorSpendExceptionRequiredCostCenterRule("vendor spend exception needs an entry");
        VendorSpendException item = VendorSpendExceptions.newVendorSpendException("", "");
        item.setCostCenter("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
